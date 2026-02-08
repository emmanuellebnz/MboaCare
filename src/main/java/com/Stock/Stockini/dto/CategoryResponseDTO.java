package com.Stock.Stockini.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;

import java.time.LocalDate;

public class CategoryResponseDTO {
    private String idCategory;
    private String name;
    private String description;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    public CategoryResponseDTO() {
    }

    public CategoryResponseDTO(String idCategory, String name, String description, LocalDate createdAt,
            LocalDate updatedAt) {
        this.idCategory = idCategory;
        this.name = name;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public CategoryResponseDTO(String categoryId, String name, String description) {
        this.idCategory = categoryId;
        this.name = name;
        this.description = description;
    }

    public String getIdCategory() {
        return idCategory;
    }

    public void setIdCategory(String idCategory) {
        this.idCategory = idCategory;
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
}