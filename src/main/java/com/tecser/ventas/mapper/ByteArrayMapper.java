package com.tecser.ventas.mapper;

import org.mapstruct.Named;
import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
public class ByteArrayMapper {

    @Named("asBase64")
    public String asBase64(byte[] bytes) {
        if (bytes == null) return null;
        return Base64.getEncoder().encodeToString(bytes);
    }

    @Named("asByteArray")
    public byte[] asByteArray(String base64) {
        if (base64 == null) return null;
        return Base64.getDecoder().decode(base64);
    }
}