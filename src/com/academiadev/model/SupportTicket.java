package com.academiadev.model;

public class SupportTicket {
    private String title;
    private String message;
    private Users author;

    public SupportTicket(String title, String message, Users author) {
        this.title = title;
        this.message = message;
        this.author = author;
    }

    // fiz o getters e setters de todos assim pra ficar mais compacto
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Users getAuthor() { return author; }
    public void setAuthor(Users author) { this.author = author; }
}