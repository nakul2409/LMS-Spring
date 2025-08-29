package com.example.demo;

import java.util.ArrayList;

public class User {
    private String name;
    private String password;
    private Role role;
    private ArrayList<Course> enrolledCourses;


    public User(String name, String password, Role role) {
        this.name = name;
        this.password = password;
        this.role = role;
        if (role == Role.STUDENT) {
            this.enrolledCourses = new ArrayList<>();
        }
    }

    // Getters
    public String getName() { return name; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public ArrayList<Course> getEnrolledCourses() { return enrolledCourses; }

    // Student-specific methods
    public void enrollInCourse(Course course) {
        if (this.role == Role.STUDENT) {
            this.enrolledCourses.add(course);
        }
    }
}
