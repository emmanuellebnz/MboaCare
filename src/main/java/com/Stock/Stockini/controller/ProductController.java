package com.Stock.Stockini.controller;

import com.Stock.Stockini.dto.ProductRequestDTO;
import com.Stock.Stockini.dto.ProductResDTO;
import com.Stock.Stockini.entity.Product;
import com.Stock.Stockini.service.product.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping(path = "/add")
    public ResponseEntity<String> createProduct(@RequestBody ProductRequestDTO productRequestDTO) {
        this.productService.addProduct(productRequestDTO);
        return ResponseEntity.status(200).body("Product created successfully");
    }

    @GetMapping(path = "/get_product/{idProduct}")
    public ResponseEntity<ProductResDTO> getProduct(@PathVariable String idProduct) {
        return ResponseEntity.status(200).body(this.productService.getProductById(idProduct));
    }

    @GetMapping(path = "/get_all_products")
    public ResponseEntity<List<ProductResDTO>> getAllProducts() {
        return ResponseEntity.status(200).body(this.productService.getAllProducts());
    }

    @PatchMapping(path = "/update_product/{idProduct}")
    public ResponseEntity<String> updateProduct(@RequestBody ProductResDTO productResDTO,
            @PathVariable String idProduct) {
        this.productService.updateProduct(productResDTO, idProduct);
        return ResponseEntity.status(200).body("Product updated successfully");
    }

    @DeleteMapping(path = "/delete_by_id/{idProduct}")
    public ResponseEntity<String> deleteProduct(@PathVariable String idProduct) {
        this.productService.deleteProductById(idProduct);
        return ResponseEntity.status(200).body("Product deleted successfully");
    }
}
