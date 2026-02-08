package com.Stock.Stockini.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String categoryId;
    private String name;
    @Column(columnDefinition = "TEXT")
    private String description;
    private String slug;
    // @Temporal(TemporalType.TIME)
    private LocalDate createdAt;
    // @Temporal(TemporalType.TIME)
    private LocalDate updatedAt;
    private Boolean status;
    @OneToMany
    private List<Product> products = new ArrayList<>();

    public Category() {
    }

    public Category(String categoryId, String name, String description, String slug, LocalDate createdAt,
            LocalDate updatedAt, Boolean status) {
        this.categoryId = categoryId;
        this.name = name;
        this.description = description;
        this.slug = slug;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public Category(String name) {
    }

    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
