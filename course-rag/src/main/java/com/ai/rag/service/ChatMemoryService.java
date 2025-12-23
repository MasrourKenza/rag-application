package com.ai.rag.service;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class ChatMemoryService {

    private final Map<String, List<String>> memory = new HashMap<>();

    public void add(String sessionId, String message) {
        memory.computeIfAbsent(sessionId, k -> new ArrayList<>()).add(message);
    }

    public String history(String sessionId) {
        return String.join("\n", memory.getOrDefault(sessionId, List.of()));
    }
}
