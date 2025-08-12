package com.ito.mobile.common;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class VectorStoreUtil {

    public static List<String> splitText(String text, int chunkSize, int maxChunks) {
        List<String> chunks = new ArrayList<>();
        int length = text.length();
        int chunkCount = 0;

        for (int start = 0; start < length && chunkCount < maxChunks; start += chunkSize) {
            int end = Math.min(length, start + chunkSize);
            chunks.add(text.substring(start, end));
            chunkCount++;
        }
        return chunks;
    }

    public static void addTextToVectorStore(String text, VectorStore vectorStore) {
        int chunkSize = 3000;
        int maxChunks = 100;

        List<String> chunks = splitText(text, chunkSize, maxChunks);

        List<Document> documents = chunks.stream()
                .map(Document::new)
                .collect(Collectors.toList());

        vectorStore.add(documents);
    }
}
