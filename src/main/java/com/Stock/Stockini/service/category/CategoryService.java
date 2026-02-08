package com.Stock.Stockini.service.category;

import com.Stock.Stockini.dto.CategoryRequestDTO;
import com.Stock.Stockini.dto.CategoryResponseDTO;

import java.util.List;

public interface CategoryService {
    void addCategory(CategoryRequestDTO categoryRequestDTO);
    CategoryResponseDTO findCategoryById(String idCategory);
    List<CategoryResponseDTO> findAllByCategoryName();
    void deleteCategoryById(String idCategory);
    void updateCategory(String category, String idCategory);
}
