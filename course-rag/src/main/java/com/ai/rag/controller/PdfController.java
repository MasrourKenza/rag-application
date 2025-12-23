package com.ai.rag.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ai.rag.service.EmbeddingService;
import com.ai.rag.service.PageChunk;
import com.ai.rag.service.PdfService;

@RestController
@RequestMapping("/api/pdf")
@CrossOrigin
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @Autowired
    private EmbeddingService embeddingService;

    @PostMapping("/upload")
    public String uploadPdf(@RequestParam String courseId,
                            @RequestParam("file") MultipartFile file)
            throws Exception {

        List<PageChunk> chunks = pdfService.extractChunks(file);
        embeddingService.store(courseId, chunks);

        return "PDF successfully indexed for course: " + courseId;
    }
}
