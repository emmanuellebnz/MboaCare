package com.Stock.Stockini.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "products_new")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String productId;
    private String name;
    @Column(columnDefinition = "TEXT")
    private String description;
    private Double price;
    private String slug;
    // @Temporal(TemporalType.TIME)
    private LocalDate createdAt;
    // @Temporal(TemporalType.TIME)
    private LocalDate updatedAt;
    private Boolean status;

    @ManyToOne
    private Category category;

    public Product() {
    }

    public Product(String productId, String name, String description, Double price, String slug, LocalDate createdAt,
            LocalDate updatedAt, Boolean status, Category category) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.slug = slug;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
        this.category = category;
    }

    public Product(String name, String description, Double price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
