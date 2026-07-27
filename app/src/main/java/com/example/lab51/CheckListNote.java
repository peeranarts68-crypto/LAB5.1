package com.example.lab51;

public class CheckListNote extends Note {
    private String items;

    public CheckListNote(String title, String items, User user) {
        super(title, user);
        this.items = items;
    }

    public String getItems() {
        return items;
    }

    public void setItems(String items) {
        this.items = items;
    }

    @Override
    public String getDetails() {
        return "CheckListNote: " + getTitle() + "\nItems: " + items + "\nBy User: " + getUser().getUsername();
    }
}