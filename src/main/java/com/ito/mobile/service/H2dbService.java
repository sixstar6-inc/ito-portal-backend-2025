package com.ito.mobile.service;

import com.ito.mobile.Dto.MobileAORepository;
import com.ito.mobile.Dto.MobileDto;
import com.ito.mobile.Dto.MobileIORepository;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class H2dbService {
    private static Logger log = LoggerFactory.getLogger(H2dbService.class);

    @Autowired
    private SimpleVectorStore vectorStore;

    @Autowired
    MobileAORepository MobileAORepository;
    @Autowired
    MobileIORepository MobileIORepository;

    @PostConstruct
    public void loadFromH2() {
        try {
            List<MobileDto> documentList = MobileAORepository.selectDocument();
            List<Document> allChunks = new ArrayList<>();

            List<MobileDto> documentIOList = MobileIORepository.selectDocument();

            documentList.addAll(documentIOList);

            documentList.forEach(map -> {
                String text = buildText(map);

                if (!text.isEmpty()) {
                    Document doc = new Document(text, Map.of(
                            "source", "h2",
                            "title", map.getDocName() == null ?  ""  : map.getDocName(),
                            "desc", map.getEtc() == null ? "" : map.getEtc() ,
                            "link", map.getDownLink() == null ? "" : map.getDownLink()
                    ));
                    allChunks.add(doc);
                }

            });

            vectorStore.add(allChunks);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String buildText(MobileDto map) {
        return Stream.of(
                        map.getDocName(),
                        map.getMenuName1(),
                        map.getMenuName2(),
                        map.getMenuName3(),
                        map.getEtc()
                )
                .filter(Objects::nonNull)
                .map(String::trim)
                .collect(Collectors.joining(" > "));
    }
}
