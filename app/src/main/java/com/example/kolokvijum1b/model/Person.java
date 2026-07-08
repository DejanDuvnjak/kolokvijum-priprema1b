package com.example.kolokvijum1b.model;

public class Person {
    private final String name;
    private final int age;
    private final boolean active;

    public Person(String name, int age, boolean active) {
        this.name = name;
        this.age = age;
        this.active = active;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isActive() { return active; }
}