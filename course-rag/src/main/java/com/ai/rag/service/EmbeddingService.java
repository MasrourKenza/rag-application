package com.ai.rag.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ai.rag.config.ChromaConfig;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.Metadata;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.store.embedding.chroma.ChromaEmbeddingStore;

@Service
public class EmbeddingService {

    private final OllamaEmbeddingModel embeddingModel;

    public EmbeddingService(OllamaEmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    public void store(String courseId, List<PageChunk> pages) {

        ChromaEmbeddingStore store =
                ChromaConfig.forCourse(courseId);

        for (PageChunk page : pages) {

            Document document = new Document(
                    page.getText(),
                    Metadata.from(Map.of("page", page.getPage()))
            );

            List<TextSegment> segments =
                    DocumentSplitters.recursive(500, 100)
                            .split(document);

            for (TextSegment segment : segments) {
                store.add(
                        embeddingModel.embed(segment.text()).content(),
                        segment
                );
            }
        }
    }
}
