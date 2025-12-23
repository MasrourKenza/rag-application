package com.ai.rag.config;

import dev.langchain4j.store.embedding.chroma.ChromaEmbeddingStore;

public class ChromaConfig {

    public static ChromaEmbeddingStore forCourse(String courseId) {
        return ChromaEmbeddingStore.builder()
                .baseUrl("http://localhost:8000")
                .collectionName(courseId)
                .build();
    }
}
