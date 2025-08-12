package com.ito.mobile.service;

import com.ito.common.GoogleDriveUtil;
import com.ito.mobile.common.VectorStoreUtil;
import jakarta.annotation.PostConstruct;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class DocumentService {
    private static Logger log = LoggerFactory.getLogger(DocumentService.class);

    @Autowired
    private VectorStore vectorStore;

    @PostConstruct
    public void googleLoadDocuments() throws Exception {
        String driveText = GoogleDriveUtil.loadText("1-OzscqjVWyeFtOl_IlSki8g-5AKNn45a");
        VectorStoreUtil.addTextToVectorStore(driveText, vectorStore);
    }
    @PostConstruct
    public void loadDocuments() {
        try {
            // ClassPath에 있는 data 폴더 로드
            File dataDir = new ClassPathResource("static/resources/data").getFile();
            if (!dataDir.exists() || !dataDir.isDirectory()) {
                throw new IllegalStateException("data 디렉토리를 찾을 수 없습니다.");
            }

            List<Document> allChunks = new ArrayList<>();
            TokenTextSplitter splitter = new TokenTextSplitter();


            String baseUrl = "/resources/data/";
            for (File file : FileUtils.listFiles(dataDir, null, true)) {
                try {
                    Resource resource = new FileSystemResource(file); // ⬅️ File → Resource
                    TikaDocumentReader reader = new TikaDocumentReader(resource);
                    List<Document> docs = reader.get();

                    for (Document doc : docs) {
                        System.out.println("DOC TEXT RAW: [" + doc.getText() + "]");
                    }

                    List<Document> chunks = splitter.apply(docs);
                    for (Document doc : chunks) {

                        doc.getMetadata().put("link", baseUrl + file.getName());
                    }

                    for (Document doc : docs) {
                        String content = doc.getText();
                        System.out.println("▶ DOC length: " + content.length());
                        System.out.println("▶ DOC preview: " + content.substring(0, Math.min(100, content.length())));
                    }
                    allChunks.addAll(chunks);

                    System.out.println("Loaded " + chunks.size() + " chunks from: " + file.getName());
                } catch (Exception ex) {
                    System.err.println("파일 처리 실패: " + file.getName());
                    ex.printStackTrace();
                }
            }

            vectorStore.add(allChunks);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
