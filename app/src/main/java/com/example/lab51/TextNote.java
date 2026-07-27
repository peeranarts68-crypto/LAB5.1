package com.example.lab51;

public class TextNote extends Note {
    private String content;

    public TextNote(String title, String content, User user) {
        super(title, user);
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String getDetails() {
        return "TextNote: " + getTitle() + "\nContent: " + content + "\nBy User: " + getUser().getUsername();
    }
}