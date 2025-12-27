package com.tecser.ventas.mapper;

import com.tecser.ventas.dto.SaleDetailDTO;
import com.tecser.ventas.model.SaleDetail;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = { ProductMapper.class })
public interface SaleDetailMapper {

    @Mapping(target = "saleId", ignore = true)
    SaleDetailDTO toDTO(SaleDetail saleDetail);

    @Mapping(target = "sale", ignore = true)
    SaleDetail toEntity(SaleDetailDTO saleDetailDTO);

    @BeanMapping(nullValuePropertyMappingStrategy = org.mapstruct.NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "sale", ignore = true)
    void updateEntityFromDTO(SaleDetailDTO saleDetailDTO, @MappingTarget SaleDetail saleDetail);
}
