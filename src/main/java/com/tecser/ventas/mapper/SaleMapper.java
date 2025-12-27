package com.tecser.ventas.mapper;

import com.tecser.ventas.dto.SaleDTO;
import com.tecser.ventas.model.Sale;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {SellerMapper.class, SaleDetailMapper.class})
public interface SaleMapper {

    SaleDTO toDTO(Sale sale);

    Sale toEntity(SaleDTO saleDTO);


    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDTO(SaleDTO saleDTO, @MappingTarget Sale sale);
}
