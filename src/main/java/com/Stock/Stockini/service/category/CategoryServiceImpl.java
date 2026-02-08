package com.Stock.Stockini.service.category;

import com.Stock.Stockini.dto.CategoryRequestDTO;
import com.Stock.Stockini.dto.CategoryResponseDTO;
import com.Stock.Stockini.entity.Category;
import com.Stock.Stockini.exception.ResourceNotFoundException;
import com.Stock.Stockini.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    @Override
    public void addCategory(CategoryRequestDTO categoryRequestDTO) {
        Category category = new Category(categoryRequestDTO.getName(),categoryRequestDTO.getDescription());
        category.setCreatedAt(LocalDate.now());
        categoryRepository.save(category);
    }

    @Override
    public CategoryResponseDTO findCategoryById(String idCategory) {
        Category category = categoryRepository.findById(idCategory).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return new CategoryResponseDTO(category.getCategoryId(), category.getName(),
                category.getDescription());
    }

    @Override
    public List<CategoryResponseDTO> findAllByCategoryName() {
        return this.categoryRepository.findAll()
                .stream()
                .map(category -> new CategoryResponseDTO(
                        category.getCategoryId(),
                        category.getName(),
                        category.getDescription(),
                        category.getCreatedAt(),
                        category.getUpdatedAt()
                ))
                .toList();
    }


    @Override
    public void deleteCategoryById(String idCategory) {
        this.categoryRepository.deleteById(idCategory);

    }

    @Override
    public void updateCategory( String category, String idCategory) {
        Category oldCategory = this.categoryRepository.findById(idCategory).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        oldCategory.setName(category);
        this.categoryRepository.save(oldCategory);

    }
}
