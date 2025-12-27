package com.tecser.ventas.dto;

import jakarta.validation.Valid;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;
import jakarta.validation.constraints.*;

@Data
public class SaleDTO {
    private Long id;

    @NotNull(message = "El vendedor es obligatorio")
    private SellerDTO seller;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate date = LocalDate.now();

    // El total lo calcula el backend
    private Double total;

    @NotNull(message = "El estado es obligatorio")
    private Boolean status = true;

    // La cantidad de productos la calcula el backend
    private Long quantityProducts;

    @NotNull(message = "Los detalles de la venta son obligatorios")
    @Size(min = 1, message = "Debe haber al menos un detalle de venta")
    @Valid
    private List<SaleDetailDTO> details;
}
