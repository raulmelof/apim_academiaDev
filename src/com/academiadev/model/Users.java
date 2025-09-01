package com.academiadev.model;

public abstract class Users {
    protected String name;
    protected String email;

    public Users(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // fiz o getters e setters de todos assim pra ficar mais compacto
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}