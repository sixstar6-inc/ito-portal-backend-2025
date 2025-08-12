package com.ito.mobile.common;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ito.mobile.Dto.SearchResultDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
public class WebSearchClient {

    private final RestTemplate restTemplate;
    private final String apiKey;
    private final String cx;
    private final String searchUrl;
    private ObjectMapper objectMapper;

    public WebSearchClient(RestTemplate restTemplate,
                           ObjectMapper objectMapper,
                           @Value("${google.search.apiKey}") String apiKey,
                           @Value("${google.search.cx}") String cx,
                           @Value("${google.search.url}") String searchUrl) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
        this.apiKey = apiKey;
        this.cx = cx;
        this.searchUrl = searchUrl;
    }

    public List<SearchResultDto> search(String query) {

        List<SearchResultDto> searchResultDtolist = new ArrayList<>();
        try {
            String siteFilter = "site:ec2-54-253-229-234.ap-southeast-2.compute.amazonaws.com";
            //String fullQuery = siteFilter + " " + query;
            String fullQuery = query;

            String url = String.format("%s?key=%s&cx=%s&q=%s", searchUrl, apiKey, cx, fullQuery);
            String jsonResult = restTemplate.getForObject(url, String.class);

            JsonNode root = objectMapper.readTree(jsonResult);
            StringBuilder sb = new StringBuilder();

            if (root.has("items")) {
                for (JsonNode item : root.get("items")) {
                    String title = item.get("title").asText();
                    String link = item.get("link").asText();
                    String snippet = item.get("snippet") == null ? "" : item.get("snippet").asText();
                    SearchResultDto searchResultDto = new SearchResultDto();
                    searchResultDto.setTitle(title);
                    searchResultDto.setSnippet(snippet);
                    searchResultDto.setUrl(link);

                    searchResultDtolist.add(searchResultDto);
                }
            }

            return searchResultDtolist;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
