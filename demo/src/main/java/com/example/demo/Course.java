package com.example.demo;

import java.util.ArrayList;

public class Course {
    private String instructorName;
    private String title;
    private String description;
    private ArrayList<Lesson> lessons;

    public Course(String instructorName, String title, String description) {
        this.instructorName = instructorName;
        this.title = title;
        this.description = description;
        this.lessons = new ArrayList<>(); // Initialize the list of lessons
    }

    // Getters
    public String getInstructorName() { return instructorName; }
    public String getTitle() { return title; }
    public ArrayList<Lesson> getLessons() { return lessons; }

    // Method to add a lesson to this course
    public void addLesson(Lesson lesson) {
        this.lessons.add(lesson);
    }
}
