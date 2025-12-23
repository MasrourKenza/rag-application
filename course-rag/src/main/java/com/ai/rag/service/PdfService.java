package com.ai.rag.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PdfService {

    public List<PageChunk> extractChunks(MultipartFile file) throws Exception {

        PDDocument document = PDDocument.load(file.getInputStream());
        PDFTextStripper stripper = new PDFTextStripper();

        List<PageChunk> chunks = new ArrayList<>();
        int totalPages = document.getNumberOfPages();

        for (int page = 1; page <= totalPages; page++) {
            stripper.setStartPage(page);
            stripper.setEndPage(page);

            String text = stripper.getText(document);

            if (!text.isBlank()) {
                chunks.add(new PageChunk(page, text));
            }
        }

        document.close();
        return chunks;
    }
}
