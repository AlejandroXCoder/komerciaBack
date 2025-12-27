package com.tecser.ventas.mapper;

import com.tecser.ventas.dto.ProductDTO;
import com.tecser.ventas.model.Product;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = ByteArrayMapper.class)
public interface ProductMapper {

    @Mapping(source = "image", target = "image", qualifiedByName = "asBase64")
    ProductDTO toDTO(Product product);

    @Mapping(source = "image", target = "image", qualifiedByName = "asByteArray")
    @Mapping(target = "saleDetails", ignore = true)
    Product toEntity(ProductDTO productDTO);


    // Ignorar campos vacios al actualizar la entidad tipo PATCH, pero ya lo trae mapstruct
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "image", target = "image", qualifiedByName = "asByteArray")
    @Mapping(target = "saleDetails", ignore = true)
    void updateEntityFromDTO(ProductDTO productDTO, @MappingTarget Product product);
}
