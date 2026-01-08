package com.studio.stablemanager.model;

import java.util.ArrayList;
import java.util.List;

public class Horse {
    private Long id;
    private String name;
    private int age;
    private String breed; // DODAJ TO POLE
    private double price;
    private List<Integer> ratings = new ArrayList<>();

    public Horse() {}

    // Zaktualizowany konstruktor pasujący do Twojej metody addHorse
    public Horse( String name, int age, String breed, double price, double initialRating) {
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.price = price;
        this.ratings.add((int) initialRating);
    }

    // Gettery i Settery - BEZ NICH THYMELEAF WYWALI BŁĄD
    public Long getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBreed() { return breed; } // KLUCZOWE DLA BŁĘDU
    public double getPrice() { return price; }
    public List<Integer> getRatings() { return ratings; }

    public double getAverageRating() {
        return ratings.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }

    public void addRating(int i) {
        ratings.add(i);
    }
}