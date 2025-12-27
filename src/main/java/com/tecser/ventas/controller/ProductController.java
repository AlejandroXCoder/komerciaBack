package com.tecser.ventas.controller;

import com.tecser.ventas.dto.ProductDTO;
import com.tecser.ventas.service.ProductService;
import com.tecser.ventas.utilities.response.ApiResponse;
import com.tecser.ventas.utilities.response.PaginationResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.Date;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Productos", description = "API para la gestión de productos")
public class ProductController {
    @Autowired
    private ProductService productService;

    @Operation(summary = "Listar todos los productos", description = "Obtiene una lista paginada de todos los productos.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Productos listados exitosamente")
    })
    @GetMapping
    public ResponseEntity<ApiResponse<PaginationResponse<ProductDTO>>> getAllProducts(Pageable pageable) {
        PaginationResponse<ProductDTO> response = productService.getAllProducts(pageable);

        ApiResponse<PaginationResponse<ProductDTO>> apiResponse = ApiResponse.<PaginationResponse<ProductDTO>>builder()
                .title("Productos listados")
                .status(200)
                .message("Los productos han sido listados exitosamente")
                .data(response)
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @Operation(summary = "Obtener un producto por ID", description = "Obtiene los detalles de un producto específico por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(dto -> {
                    ApiResponse<ProductDTO> response = ApiResponse.<ProductDTO>builder()
                            .title("Producto encontrado")
                            .status(200)
                            .message("El producto ha sido encontrado exitosamente")
                            .data(dto)
                            .build();
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear un nuevo producto", description = "Registra un nuevo producto en el sistema.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Producto creado exitosamente")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(@RequestBody @Valid ProductDTO productDTO) {
        ProductDTO saved = productService.saveProduct(productDTO);
        ApiResponse<ProductDTO> response = ApiResponse.<ProductDTO>builder()
                .title("Producto registrado")
                .status(201)
                .message("El producto ha sido registrado exitosamente")
                .data(saved)
                .build();
        return ResponseEntity.status(201).body(response);
    }

    @Operation(summary = "Actualizar un producto existente", description = "Actualiza los datos de un producto existente por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Producto actualizado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductDTO>> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        ProductDTO updated = productService.updateProduct(id, productDTO);
        ApiResponse<ProductDTO> response = ApiResponse.<ProductDTO>builder()
                .title("Producto actualizado")
                .status(200)
                .message("El producto ha sido actualizado exitosamente")
                .data(updated)
                .build();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Eliminar un producto", description = "Elimina un producto del sistema por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Producto eliminado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .title("Producto eliminado")
                .status(200)
                .message("El producto ha sido eliminado exitosamente")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }
}
