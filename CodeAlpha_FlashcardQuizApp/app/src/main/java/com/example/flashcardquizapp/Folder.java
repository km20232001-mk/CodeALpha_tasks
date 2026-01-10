package com.example.flashcardquizapp;

public class Folder {
    String name;
    int color;
    int icon;

    public Folder(String name, int color) {
        this.name = name;
        this.color = color;
        this.icon = 0;
    }

    public String getName() {
        return name;
    }

    public int getColor() {
        return color;
    }

    public int getIcon() {
        return icon;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }
}
