package com.tecser.ventas.mapper;

import com.tecser.ventas.dto.SellerDTO;
import com.tecser.ventas.model.Seller;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = ByteArrayMapper.class)
public interface SellerMapper {

    @Mapping(source = "photo", target = "photo", qualifiedByName = "asBase64")
    SellerDTO toDTO(Seller seller);

    @Mapping(source = "photo", target = "photo", qualifiedByName = "asByteArray")
    @Mapping(target = "sales", ignore = true)
    Seller toEntity(SellerDTO sellerDTO);

    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "photo", target = "photo", qualifiedByName = "asByteArray")
    @Mapping(target = "sales", ignore = true)
    void updateEntityFromDTO(SellerDTO sellerDTO, @MappingTarget Seller seller);
}
