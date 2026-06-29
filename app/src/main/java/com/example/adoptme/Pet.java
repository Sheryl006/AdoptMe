package com.example.adoptme;

public class Pet {
    private String name;
    private String breed;
    private String age;
    private String gender;
    private String status;
    private String type;
    private int imageRes;

    public Pet(String name, String breed, String age, String gender, String status, String type, int imageRes) {
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.gender = gender;
        this.status = status;
        this.type = type;
        this.imageRes = imageRes;
    }

    public String getName() { return name; }
    public String getBreed() { return breed; }
    public String getAge() { return age; }
    public String getGender() { return gender; }
    public String getStatus() { return status; }
    public String getType() { return type; }
    public int getImageRes() { return imageRes; }
}
