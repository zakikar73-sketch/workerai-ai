package com.example.mynotes;

public class Note {
    public long id;
    public String title;
    public String content;
    public String color;

    public Note(long id, String title, String content, String color) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.color = color;
    }
}