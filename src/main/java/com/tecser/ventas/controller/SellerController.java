package com.tecser.ventas.controller;

import com.tecser.ventas.dto.SellerDTO;
import com.tecser.ventas.service.SellerService;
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
@RequestMapping("/api/sellers")
@Tag(name = "Vendedores", description = "API para la gestión de vendedores")
public class SellerController {
    @Autowired
    private SellerService sellerService;

    @Operation(summary = "Listar todos los vendedores", description = "Obtiene una lista paginada de todos los vendedores.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vendedores listados exitosamente")
    })
    @GetMapping
    public ResponseEntity<ApiResponse<PaginationResponse<SellerDTO>>> getAllSellers(Pageable pageable) {
        PaginationResponse<SellerDTO> response = sellerService.getAllSellers(pageable);
        ApiResponse<PaginationResponse<SellerDTO>> apiResponse = ApiResponse.<PaginationResponse<SellerDTO>>builder()
                .title("Vendedores listados")
                .status(200)
                .message("Los vendedores han sido listados exitosamente")
                .data(response)
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    @Operation(summary = "Obtener un vendedor por ID", description = "Obtiene los detalles de un vendedor específico por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vendedor encontrado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Vendedor no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SellerDTO>> getSellerById(@PathVariable Long id) {
        return sellerService.getSellerById(id)
                .map(dto -> {
                    ApiResponse<SellerDTO> response = ApiResponse.<SellerDTO>builder()
                            .title("Vendedor encontrado")
                            .status(200)
                            .message("El vendedor ha sido encontrado exitosamente")
                            .data(dto)
                            .build();
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Crear un nuevo vendedor", description = "Registra un nuevo vendedor en el sistema.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Vendedor creado exitosamente")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<SellerDTO>> createSeller(@RequestBody SellerDTO sellerDTO) {
        SellerDTO saved = sellerService.saveSeller(sellerDTO);
        ApiResponse<SellerDTO> response = ApiResponse.<SellerDTO>builder()
                .title("Vendedor registrado")
                .status(201)
                .message("El vendedor ha sido registrado exitosamente")
                .data(saved)
                .build();
        return ResponseEntity.status(201).body(response);
    }

    @Operation(summary = "Actualizar un vendedor existente", description = "Actualiza los datos de un vendedor existente por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vendedor actualizado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Vendedor no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SellerDTO>> updateSeller(@PathVariable Long id, @RequestBody SellerDTO sellerDTO) {
        sellerDTO.setId(id);
        SellerDTO updated = sellerService.saveSeller(sellerDTO);
        ApiResponse<SellerDTO> response = ApiResponse.<SellerDTO>builder()
                .title("Vendedor actualizado")
                .status(200)
                .message("El vendedor ha sido actualizado exitosamente")
                .data(updated)
                .build();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Eliminar un vendedor", description = "Elimina un vendedor del sistema por su ID.")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Vendedor eliminado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Vendedor no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSeller(@PathVariable Long id) {
        sellerService.deleteSeller(id);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .title("Vendedor eliminado")
                .status(200)
                .message("El vendedor ha sido eliminado exitosamente")
                .data(null)
                .build();
        return ResponseEntity.ok(response);
    }
}
