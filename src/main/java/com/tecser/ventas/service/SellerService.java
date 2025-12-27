package com.tecser.ventas.service;

import com.tecser.ventas.dto.SellerDTO;
import com.tecser.ventas.mapper.SellerMapper;
import com.tecser.ventas.model.Seller;
import com.tecser.ventas.repository.SellerRepository;
import com.tecser.ventas.utilities.response.PaginationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class SellerService {
    @Autowired
    private SellerRepository sellerRepository;
    @Autowired
    private SellerMapper sellerMapper;

    // Listar vendedores paginados y ordenados
    public PaginationResponse<SellerDTO> getAllSellers(Pageable pageable) {
        Page<Seller> page = sellerRepository.findAll(pageable);
        return new PaginationResponse<>(
            page.map(sellerMapper::toDTO).getContent(),
            page.getNumber(),
            (int) page.getTotalElements(),
            page.getTotalPages()
        );
    }

    // Buscar vendedor por ID
    public Optional<SellerDTO> getSellerById(Long id) {
        return sellerRepository.findById(id).map(sellerMapper::toDTO);
    }

    // Crear o actualizar vendedor
    @Transactional
    public SellerDTO saveSeller(SellerDTO sellerDTO) {
        Seller seller = sellerRepository.findById(sellerDTO.getId())
                .orElseGet(Seller::new); // Crea una nueva instancia si no existe

        sellerMapper.updateEntityFromDTO(sellerDTO, seller); // Actualiza la entidad con datos del DTO

        Seller saved = sellerRepository.save(seller);
        return sellerMapper.toDTO(saved);
    }

    // Eliminar vendedor
    public void deleteSeller(Long id) {
        sellerRepository.deleteById(id);
    }
}
