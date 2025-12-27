package com.tecser.ventas.service;

import com.tecser.ventas.dto.ProductDTO;
import com.tecser.ventas.mapper.ProductMapper;
import com.tecser.ventas.model.Product;
import com.tecser.ventas.repository.ProductRepository;
import com.tecser.ventas.utilities.response.PaginationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductMapper productMapper;

    // Listar productos paginados y ordenados
    public PaginationResponse<ProductDTO> getAllProducts(Pageable pageable) {
        Page<Product> page = productRepository.findAll(pageable);
        return new PaginationResponse<>(
            page.map(productMapper::toDTO).getContent(),
            page.getNumber(),
            (int) page.getTotalElements(),
            page.getTotalPages()
        );
    }

    // Buscar producto por ID
    public Optional<ProductDTO> getProductById(Long id) {
        return productRepository.findById(id).map(productMapper::toDTO);
    }

    // Crear o actualizar producto
    public ProductDTO saveProduct(ProductDTO productDTO) {
        Product product = productMapper.toEntity(productDTO);
        Product saved = productRepository.save(product);
        return productMapper.toDTO(saved);
    }

    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
        productMapper.updateEntityFromDTO(productDTO, existing);
        Product saved = productRepository.save(existing);
        return productMapper.toDTO(saved);
    }

    // Eliminar producto
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
