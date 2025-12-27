package com.tecser.ventas.utilities.response;

import lombok.Builder;
import lombok.Data;
import java.util.Date;

// Permite estandarizar el formato de respuesta.
@Data
@Builder
public class ApiResponse<T> {
    private String title;
    private int status;
    private String message;
    private T data;
}

