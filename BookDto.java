package com.example.bookmanagement.dto;

public class BookDto {
    private String title;
    private int pages;
    private String authorName;

    public BookDto() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
}
