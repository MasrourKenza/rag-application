package com.ai.rag.service;

public class PageChunk {

    private int page;
    private String text;

    public PageChunk(int page, String text) {
        this.page = page;
        this.text = text;
    }

    public int getPage() {
        return page;
    }

    public String getText() {
        return text;
    }
}
