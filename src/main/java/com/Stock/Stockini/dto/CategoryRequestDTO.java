package com.Stock.Stockini.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;

public class CategoryRequestDTO {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String idCategory;
    @NotEmpty(message = "Fill in this field")
    private String name;
    @NotEmpty(message = "Fill in this field")
    private String description;

    public CategoryRequestDTO() {
    }

    public CategoryRequestDTO(String name, String description, String slug) {
        this.name = name;
        this.description = description;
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

}
