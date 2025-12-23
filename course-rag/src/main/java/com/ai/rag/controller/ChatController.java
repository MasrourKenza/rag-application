package com.ai.rag.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ai.rag.service.RagService;

@RestController
@RequestMapping("/api/chat")

public class ChatController {

    @Autowired
    private RagService ragService;

    // 🔹 NORMAL CHAT
    @PostMapping
    public String chat(@RequestParam String courseId,
                       @RequestParam String sessionId,
                       @RequestBody String question) {

        return ragService.ask(courseId, sessionId, question);
    }

    // 🔹 QUIZ GENERATION
    @PostMapping("/quiz")
    public String quiz(@RequestParam String courseId,
                       @RequestBody String topic) {

        String prompt =
                "Generate 3 quiz questions with answers " +
                "from the course material about: " + topic;

        return ragService.ask(courseId, "quiz", prompt);
    }
}
