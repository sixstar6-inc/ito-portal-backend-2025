package com.ito.mobile.controller;

import com.ito.mobile.service.HybridDocumentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
public class ChatController {


    private final VertexAiGeminiChatModel chatModel;
    private final SimpleVectorStore simpleVectorStore;
    //private final VertexAiTextEmbeddingModel embeddingModel;

    public ChatController(VertexAiGeminiChatModel chatModel, SimpleVectorStore simpleVectorStore) {
        this.chatModel = chatModel;
        //    this.embeddingModel = embeddingModel;
        this.simpleVectorStore = simpleVectorStore;
    }

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);

    @Autowired
    private EmbeddingModel embeddingModel;

    @Autowired
    private HybridDocumentService hybridDocumentService;

    record ChatRequestPayload(String prompt) {}

    @PostMapping(value = "/chat", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> chat(@RequestBody ChatRequestPayload message) {
        String prompt = message.prompt();

        // 1차 검색
        List<Document> localDocs = simpleVectorStore.similaritySearch(SearchRequest.builder()
                .query(prompt)
                .topK(5)
                .similarityThreshold(0.8)
                .build());

        // Web 검색 결과 추가
        hybridDocumentService.addWebSearchResults(simpleVectorStore, prompt);

        // 2차 검색
        List<Document> webDocs = simpleVectorStore.similaritySearch(SearchRequest.builder()
                .query(prompt)
                .topK(3)
                .similarityThreshold(0.5)
                .build());

        // 문서 병합
        Set<Document> mergedDocs = new LinkedHashSet<>(localDocs);
        mergedDocs.addAll(webDocs);

        String context = mergedDocs.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n\n"));

        SystemMessage systemMessage = new SystemMessage.Builder()
                .text("""
                ITO 지식 포털 서비스는 DB Inc 에서 개발한 서비스로 ITO 프로세스에 대한 다양한 지식을 제공해줘. 
                """ + context
                )
                .build();

        UserMessage userMessage = new UserMessage.Builder()
                .text(prompt)
                .build();

        String answer = chatModel.call(systemMessage, userMessage);

        // 🔗 링크 추출
        String topLink = mergedDocs.stream()
                .map(doc -> Optional.ofNullable(doc.getMetadata())
                        .map(meta -> meta.get("link"))
                        .orElse(null))
                .filter(Objects::nonNull)
                .map(Object::toString)
                .findFirst()
                .orElse(null);


        return Map.of("answer", answer.replaceAll("(?<!\\n)\\n(?!\\n)", "\n\n"), "sources", topLink);
    }
}
