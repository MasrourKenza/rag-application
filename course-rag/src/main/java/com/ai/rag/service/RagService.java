package com.ai.rag.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ai.rag.config.ChromaConfig;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.ollama.OllamaEmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingMatch;
import dev.langchain4j.store.embedding.chroma.ChromaEmbeddingStore;

@Service
public class RagService {

    private final OllamaChatModel chatModel;
    private final OllamaEmbeddingModel embeddingModel;
    private final ChatMemoryService memory;

    public RagService(OllamaChatModel chatModel,
                      OllamaEmbeddingModel embeddingModel,
                      ChatMemoryService memory) {
        this.chatModel = chatModel;
        this.embeddingModel = embeddingModel;
        this.memory = memory;
    }

    public String ask(String courseId, String sessionId, String question) {

        ChromaEmbeddingStore store =
                ChromaConfig.forCourse(courseId);

        Embedding embedding = embeddingModel.embed(question).content();

        List<EmbeddingMatch<TextSegment>> matches =
                store.findRelevant(embedding, 4, 0.6);

        String context = matches.stream()
                .map(m -> "Page " + m.embedded().metadata().get("page")
                        + ": " + m.embedded().text())
                .collect(Collectors.joining("\n"));

        memory.add(sessionId, "User: " + question);

        String prompt =
                "Conversation history:\n" + memory.history(sessionId) + "\n\n" +
                "Answer ONLY from content below.\n\n" +
                context + "\n\nQuestion:\n" + question;

        String answer = chatModel.generate(prompt);

        memory.add(sessionId, "Assistant: " + answer);

        return answer + "\n\nSources:\n" + context;
    }
}
