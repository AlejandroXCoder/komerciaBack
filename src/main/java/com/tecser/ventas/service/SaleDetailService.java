package com.tecser.ventas.service;

import com.tecser.ventas.dto.SaleDetailDTO;
import com.tecser.ventas.mapper.SaleDetailMapper;
import com.tecser.ventas.model.SaleDetail;
import com.tecser.ventas.repository.SaleDetailRepository;
import com.tecser.ventas.repository.SaleRepository;
import com.tecser.ventas.utilities.response.PaginationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SaleDetailService {
    @Autowired
    private SaleDetailRepository saleDetailRepository;
    @Autowired
    private SaleDetailMapper saleDetailMapper;
    @Autowired
    private SaleRepository saleRepository;

    // Listar detalles de venta paginados y ordenados
    public PaginationResponse<SaleDetailDTO> getAllSaleDetails(Pageable pageable) {
        Page<SaleDetail> page = saleDetailRepository.findAll(pageable);
        return new PaginationResponse<>(
            page.map(saleDetailMapper::toDTO).getContent(),
            page.getNumber(),
            (int) page.getTotalElements(),
            page.getTotalPages()
        );
    }

    // Buscar detalle por ID
    public Optional<SaleDetailDTO> getSaleDetailById(Long id) {
        return saleDetailRepository.findById(id).map(saleDetailMapper::toDTO);
    }

    // Crear o actualizar detalle de venta
    public SaleDetailDTO saveSaleDetail(SaleDetailDTO saleDetailDTO) {
        // Validar que la venta asociada existe
        if (saleDetailDTO.getSaleId() == null || !saleRepository.existsById(saleDetailDTO.getSaleId())) {
            throw new IllegalArgumentException("La venta asociada no existe");
        }
        SaleDetail saleDetail = saleDetailMapper.toEntity(saleDetailDTO);
        SaleDetail saved = saleDetailRepository.save(saleDetail);
        return saleDetailMapper.toDTO(saved);
    }

    // Eliminar detalle de venta
    public void deleteSaleDetail(Long id) {
        saleDetailRepository.deleteById(id);
    }
}
