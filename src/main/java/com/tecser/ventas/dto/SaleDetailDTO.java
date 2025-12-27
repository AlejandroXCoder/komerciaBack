package com.tecser.ventas.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SaleDetailDTO {
    private Long id;

    @NotNull(message = "El producto es obligatorio")
    private ProductDTO product;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser al menos 1")
    private Long quantity;

    // El unitPrice lo calcula el backend
    private Double unitPrice;

    // El subtotal lo calcula el backend
    private Double subtotal;

    // El saleId lo maneja el backend
    private Long saleId;
}
