package com.ito.mobile.service;

import com.ito.mobile.Dto.SearchResultDto;
import com.ito.mobile.common.HtmlToPlainText;
import com.ito.mobile.common.WebSearchClient;
import org.jsoup.Jsoup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class HybridDocumentService {
    @Autowired
    private WebSearchClient webSearchClient; // 커스텀 웹 검색 API 클라이언트

    private static Logger logger = LoggerFactory.getLogger(HybridDocumentService.class);

    public void addWebSearchResults(VectorStore vectorStore, String query) {

        List<SearchResultDto> results = webSearchClient.search(query);

        if (results != null && !results.isEmpty()) {
            List<Document> documents = results.stream()
                    .map(item -> {
                        String text = HtmlToPlainText.getPlainText(Jsoup.parse(item.getSnippet()).body());

                        return new Document(
                                text,
                                Map.of(
                                        "source", "web",
                                        "title", item.getTitle(),
                                        "link", item.getUrl()
                                )
                        );
                    })
                    .toList();

            vectorStore.add(documents);
        }
    }

}
