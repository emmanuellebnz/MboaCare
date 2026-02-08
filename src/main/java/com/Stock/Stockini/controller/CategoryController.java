package com.Stock.Stockini.controller;

import com.Stock.Stockini.dto.CategoryRequestDTO;
import com.Stock.Stockini.dto.CategoryResponseDTO;
import com.Stock.Stockini.service.category.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping(path = "/add_categories")
    public ResponseEntity<String> createCategory(@RequestBody @Valid CategoryRequestDTO categoryRequestDTO) {
        this.categoryService.addCategory(categoryRequestDTO);
        return ResponseEntity.status(200).body("Category added successfully");
    }

    @GetMapping(path = "/get_all_categories")
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategories() {
        return ResponseEntity.status(200).body(this.categoryService.findAllByCategoryName());
    }

    @GetMapping(path = "/get_all_category/{idCategory}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable String idCategory) {
        return ResponseEntity.status(200).body(this.categoryService.findCategoryById(idCategory));
    }

    @PutMapping(path = "/update_category/{idCategory}")
    public ResponseEntity<String> updateCategory(@PathVariable String idCategory, String category) {
        this.categoryService.updateCategory(category, idCategory);
        return ResponseEntity.status(200).body("Category updated successfully");
    }

    @DeleteMapping("/delete_category/{idCategory}")
    public ResponseEntity<String> deleteCategory(@PathVariable String idCategory) {
        this.categoryService.deleteCategoryById(idCategory);
        return ResponseEntity.status(200).body("Category deleted successfully");
    }
}
