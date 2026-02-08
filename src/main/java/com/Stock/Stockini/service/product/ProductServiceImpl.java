package com.Stock.Stockini.service.product;

import com.Stock.Stockini.dto.ProductRequestDTO;
import com.Stock.Stockini.dto.ProductResDTO;
import com.Stock.Stockini.entity.Product;
import com.Stock.Stockini.exception.ResourceNotFoundException;
import com.Stock.Stockini.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final com.Stock.Stockini.repository.CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository,
            com.Stock.Stockini.repository.CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void addProduct(ProductRequestDTO productRequestDTO) {
        Product product = new Product(productRequestDTO.getName(),
                productRequestDTO.getDescription(),
                productRequestDTO.getPrice());
        product.setCreatedAt(LocalDate.now());
        product.setUpdatedAt(LocalDate.now());
        product.setStatus(true);
        product.setSlug(product.getName().toLowerCase().replace(" ", "-"));

        // Assign first category found to satisfy constraint if any
        categoryRepository.findAll().stream().findFirst().ifPresent(product::setCategory);

        this.productRepository.save(product);
    }

    @Override
    public ProductResDTO getProductById(String idProduct) {
        Product product = productRepository.findById(idProduct)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return new ProductResDTO(product.getProductId(),
                product.getName(),
                product.getDescription(),
                product.getPrice());
    }

    @Override
    public List<ProductResDTO> getAllProducts() {
        return this.productRepository.findAll()
                .stream().map(product -> {
                    return new ProductResDTO(
                            product.getProductId(),
                            product.getName(),
                            product.getDescription(),
                            product.getPrice());
                }).toList();
    }

    @Override
    public void updateProduct(ProductResDTO productResDTO, String idProduct) {
        Product oldProduct = productRepository.findById(idProduct)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        oldProduct.setName(productResDTO.getName());
        oldProduct.setDescription(productResDTO.getDescription());
        oldProduct.setPrice(productResDTO.getPrice());
        oldProduct.setUpdatedAt(LocalDate.now());

        productRepository.saveAndFlush(oldProduct);
    }

    @Override
    public void deleteProductById(String idProduct) {
        this.productRepository.deleteById(idProduct);
    }
}
