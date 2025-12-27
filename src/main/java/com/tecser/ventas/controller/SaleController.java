package com.tecser.ventas.controller;

import com.tecser.ventas.dto.SaleDTO;
import com.tecser.ventas.service.SaleService;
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

@RestController
@RequestMapping("/api/sales")
@Tag(name = "Ventas", description = "API para la gestión de ventas")
public class SaleController {
    @Autowired
    private SaleService saleService;

    @Operation(summary = "Listar todas las ventas", description = "Obtiene una lista paginada de todas las ventas.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Ventas listadas exitosamente")
    })
    @GetMapping
    public ResponseEntity<ApiResponse<PaginationResponse<SaleDTO>>> getAllSales(Pageable pageable) {
        PaginationResponse<SaleDTO> response = saleService.getAllSales(pageable);
        ApiResponse<PaginationResponse<SaleDTO>> apiResponse = ApiResponse.<PaginationResponse<SaleDTO>>builder()
                .title("Ventas listadas")
                .status(200)
                .message("Las ventas han sido listadas exitosamente")
                .data(response)
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @Operation(summary = "Obtener una venta por ID", description = "Obtiene los detalles de una venta específica por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Venta encontrada"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Venta no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SaleDTO>> getSaleById(@PathVariable Long id) {
        return saleService.getSaleById(id)
                .map(dto -> {
                    ApiResponse<SaleDTO> response = ApiResponse.<SaleDTO>builder()
                            .title("Venta encontrada")
                            .status(200)
                            .message("La venta ha sido encontrada exitosamente")
                            .data(dto)
                            .build();
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear una nueva venta", description = "Registra una nueva venta en el sistema.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Venta creada exitosamente")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<SaleDTO>> createSale(@RequestBody @Valid SaleDTO saleDTO) {
        SaleDTO saved = saleService.saveSale(saleDTO);
        ApiResponse<SaleDTO> response = ApiResponse.<SaleDTO>builder()
                .title("Venta registrada")
                .status(201)
                .message("La venta ha sido registrada exitosamente")
                .data(saved)
                .build();
        return ResponseEntity.status(201).body(response);
    }

    @Operation(summary = "Actualizar una venta existente", description = "Actualiza los datos de una venta existente por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Venta actualizada exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Venta no encontrada")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SaleDTO>> updateSale(@PathVariable Long id, @RequestBody SaleDTO saleDTO) {
        SaleDTO updated = saleService.updateSale(id, saleDTO);
        ApiResponse<SaleDTO> response = ApiResponse.<SaleDTO>builder()
                .title("Venta actualizada")
                .status(200)
                .message("La venta ha sido actualizada exitosamente")
                .data(updated)
                .build();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Eliminar una venta", description = "Elimina una venta del sistema por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Venta eliminada exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Venta no encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSale(@PathVariable Long id) {
        saleService.deleteSale(id);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .title("Venta eliminada")
                .status(200)
                .message("La venta ha sido eliminada exitosamente")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }
}
