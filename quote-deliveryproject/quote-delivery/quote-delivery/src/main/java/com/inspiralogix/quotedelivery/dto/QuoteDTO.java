package com.inspiralogix.quotedelivery.dto;

public class QuoteDTO {
    private String text;
    private String author;
    private String category;

    // Constructors
    public QuoteDTO() {
    }

    public QuoteDTO(String text, String author, String category) {
        this.text = text;
        this.author = author;
        this.category = category;
    }

    // Getters and Setters
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}