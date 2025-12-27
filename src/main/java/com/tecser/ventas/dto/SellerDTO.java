package com.tecser.ventas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SellerDTO {
    private Long id;
    private String photo;

    @NotNull(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    private String name;
    
    @NotNull
    @Email(message = "El email debe tener un formato válido")
    private String email;

    @NotNull(message = "El estado es obligatorio")
    private Boolean status;
}
