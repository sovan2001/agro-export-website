package com.export.agroexport.model;

import jakarta.persistence.*;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category;
    private String name;
    private String description;
    private String imageUrl;

    public Product() {
    }

    public Product(Long id, String category, String name, String description, String imageUrl) {
        this.id = id;
        this.category = category;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    // Getters
    public Long getId() { return id; }
    public String getCategory() { return category; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setCategory(String category) { this.category = category; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
