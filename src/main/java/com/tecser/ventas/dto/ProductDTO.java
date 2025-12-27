package com.tecser.ventas.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class ProductDTO {
    private Long id;

    private String image;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    private String name;

    @Size(max = 255, message = "La descripción no puede superar 255 caracteres")
    private String description;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private Double price;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Long stock;

    @NotNull(message = "El estado es obligatorio")
    private Boolean status = true;
}
