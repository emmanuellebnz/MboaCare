package com.Stock.Stockini.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class ProductRequestDTO {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String productId;
    @NotEmpty(message = "Veillez entrer votre nom")
    private String name;
    private String description;
    @NotNull(message = "fill in the informations")
    private Double price;
    private String slug;
    private LocalDate createdAt;

    public ProductRequestDTO() {
    }

    public ProductRequestDTO(String productId, String name, String description, Double price, String slug, LocalDate createdAt) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.slug = slug;
        this.createdAt = createdAt;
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
}
