package com.ito.config;

import org.springframework.ai.document.Document;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Configuration
public class VectorStoreConfig {

    @Bean
    public VectorStore vectorStore(EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }

    @Bean
    SimpleVectorStore simpleVectorStore(EmbeddingModel embeddingModel) throws IOException {
        var simpleVectorStore = SimpleVectorStore.builder(embeddingModel).build();

        Document document1 = new Document("단계 : 프로젝트 계획 > 사전단계 , 문서 구분: 산출물,  문서명 : IT 프로젝트 검토 요청서, 문서 설명 : 프로젝트 계획 단계에서 사전에 긴급성 또는 추진방향과 개발 요역비 등 검토 사항 작성"
                ,Map.of("source", "web","title", "","link", "")
        );
        Document document2 = new Document("단계 : 프로젝트 계획 > 사전단계 , 문서 구분: 산출물, 문서명 : 제안 요청서 , 문서 설명 : 사업 개요 / 제안 요청사항 / 제안 안내(일정 및 장소) 관련 내용 작성",Map.of("source", "web","title", "","link", ""));
        Document document3 = new Document("단계 : 프로젝트 계획 > 프로젝트 발의 , 문서 구분: 절차서, 문서명 : BMT PoC 수행 절차서 , 문서 설명 : 최적의 IT 시스템 도입을 위한 사전 BMT/PoC 수행과 관련된 세부 업무 처리 절차를 규정",Map.of("source", "web","title", "","link", ""));
        Document document4 = new Document("단계 : 프로젝트 수행 > 분석 , 문서 구분: 지침서, 문서명 : 프로젝트관리지침 , 문서 설명 : 개발 프로젝트 진행시 체계적인 진행 관리 및 효율적인 품질 관리 활동을 수행하기 위한 문서",Map.of("source", "web","title", "","link", ""));
        Document document5 = new Document("단계 : 프로젝트 수행 > 인수 , 문서 구분: 지침서, 문서명 : 시스템인수지침 , 문서 설명 : 프로젝트에서 개발된 시스템을 IT 조직에서 인수 시 해당 업무의 계획과 시행시 참조할 가이드라인 제시",Map.of("source", "web","title", "","link", ""));
        Document document6 = new Document("단계 : 운영 > ITO 프로세스 , 문서 구분: 산출물, 문서명 : 장애오류전파 프로세스 , 문서 설명 : IT운영조직에서 장애 발생시 전파 프로세스를 도식화 하여 이해하기 쉽도록 작성한 문서",Map.of("source", "web","title", "","link", ""));
        //simpleVectorStore.add(List.of(document1));
        simpleVectorStore.add(List.of(document1, document2, document3, document4, document5, document6));

        return simpleVectorStore;
    }
}

