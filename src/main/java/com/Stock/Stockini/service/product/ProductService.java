package com.Stock.Stockini.service.product;

import com.Stock.Stockini.dto.ProductRequestDTO;
import com.Stock.Stockini.dto.ProductResDTO;

import java.util.List;

public interface ProductService {
    void addProduct(ProductRequestDTO productRequestDTO);

    ProductResDTO getProductById(String idProduct);

    List<ProductResDTO> getAllProducts();

    void updateProduct(ProductResDTO productResDTO, String idProduct);

    void deleteProductById(String idProduct);
}
