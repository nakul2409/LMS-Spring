package com.example.demo;

public class Lesson {
    private String title;
    private String videoUrl;
    private String description;

    public Lesson(String title, String description,String videoUrl) {
        this.title = title;
        this.videoUrl = videoUrl;
        this.description=description;
    }

    // Getters
    public String getTitle() { return title; }
    public String getVideoUrl() { return videoUrl; }
    public String getDescription() {
        return description;
    }
}
