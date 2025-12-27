package com.tecser.ventas.controller;

import com.tecser.ventas.dto.SaleDetailDTO;
import com.tecser.ventas.service.SaleDetailService;
import com.tecser.ventas.utilities.response.ApiResponse;
import com.tecser.ventas.utilities.response.PaginationResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/api/sale-details")
@Tag(name = "Detalles de Venta", description = "API para la gestión de los detalles de venta")
public class SaleDetailController {
    @Autowired
    private SaleDetailService saleDetailService;

    @Operation(summary = "Listar todos los detalles de venta", description = "Obtiene una lista paginada de todos los detalles de venta.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Detalles de venta listados exitosamente")
    })
    @GetMapping
    public ResponseEntity<ApiResponse<PaginationResponse<SaleDetailDTO>>> getAllSaleDetails(Pageable pageable) {
        PaginationResponse<SaleDetailDTO> response = saleDetailService.getAllSaleDetails(pageable);
        ApiResponse<PaginationResponse<SaleDetailDTO>> apiResponse = ApiResponse.<PaginationResponse<SaleDetailDTO>>builder()
                .title("Detalles de venta listados")
                .status(200)
                .message("Los detalles de venta han sido listados exitosamente")
                .data(response)
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @Operation(summary = "Obtener un detalle de venta por ID", description = "Obtiene los detalles de un detalle de venta específico por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Detalle de venta encontrado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Detalle de venta no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SaleDetailDTO>> getSaleDetailById(@PathVariable Long id) {
        return saleDetailService.getSaleDetailById(id)
                .map(dto -> {
                    ApiResponse<SaleDetailDTO> response = ApiResponse.<SaleDetailDTO>builder()
                            .title("Detalle de venta encontrado")
                            .status(200)
                            .message("Los detalles de venta han sido encontrados exitosamente")
                            .data(dto)
                            .build();
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear un nuevo detalle de venta", description = "Registra un nuevo detalle de venta en el sistema.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Detalle de venta creado exitosamente")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<SaleDetailDTO>> createSaleDetail(@RequestBody SaleDetailDTO saleDetailDTO) {
        SaleDetailDTO saved = saleDetailService.saveSaleDetail(saleDetailDTO);
        ApiResponse<SaleDetailDTO> response = ApiResponse.<SaleDetailDTO>builder()
                .title("Detalle de venta creado")
                .status(201)
                .message("El detalle de venta ha sido creado exitosamente")
                .data(saved)
                .build();
        return ResponseEntity.status(201).body(response);
    }

    @Operation(summary = "Actualizar un detalle de venta existente", description = "Actualiza los datos de un detalle de venta existente por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Detalle de venta actualizado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Detalle de venta no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SaleDetailDTO>> updateSaleDetail(@PathVariable Long id, @RequestBody SaleDetailDTO saleDetailDTO) {
        saleDetailDTO.setId(id);
        SaleDetailDTO updated = saleDetailService.saveSaleDetail(saleDetailDTO);
        ApiResponse<SaleDetailDTO> response = ApiResponse.<SaleDetailDTO>builder()
                .title("Detalle de venta actualizado")
                .status(200)
                .message("El detalle de venta ha sido actualizado exitosamente")
                .data(updated)
                .build();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Eliminar un detalle de venta", description = "Elimina un detalle de venta del sistema por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Detalle de venta eliminado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Detalle de venta no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSaleDetail(@PathVariable Long id) {
        saleDetailService.deleteSaleDetail(id);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .title("Detalle de venta eliminado")
                .status(200)
                .message("El detalle de venta ha sido eliminado exitosamente")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }
}