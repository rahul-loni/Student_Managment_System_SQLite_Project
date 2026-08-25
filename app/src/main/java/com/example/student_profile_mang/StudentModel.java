package com.example.student_profile_mang;

public class StudentModel {

    private String id;
    private String name;
    private String description;
    private String marks;
    private String imageUri;

    public StudentModel(
            String id,
            String name,
            String description,
            String marks,
            String imageUri) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.marks = marks;
        this.imageUri = imageUri;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getMarks() {
        return marks;
    }

    public String getImageUri() {
        return imageUri;
    }
}