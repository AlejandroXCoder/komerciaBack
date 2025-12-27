package com.tecser.ventas.service;

import com.tecser.ventas.dto.SaleDTO;
import com.tecser.ventas.mapper.SaleMapper;
import com.tecser.ventas.model.Product;
import com.tecser.ventas.model.Sale;
import com.tecser.ventas.model.SaleDetail;
import com.tecser.ventas.repository.ProductRepository;
import com.tecser.ventas.repository.SaleDetailRepository;
import com.tecser.ventas.repository.SaleRepository;
import com.tecser.ventas.utilities.response.PaginationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SaleService {
    @Autowired
    private SaleRepository saleRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private SaleDetailRepository saleDetailRepository;
    @Autowired
    private SaleMapper saleMapper;

    // Listar ventas paginadas y ordenadas
    public PaginationResponse<SaleDTO> getAllSales(Pageable pageable) {
        Page<Sale> page = saleRepository.findAll(pageable);
        return new PaginationResponse<>(
            page.map(saleMapper::toDTO).getContent(),
            page.getNumber(),
            (int) page.getTotalElements(),
            page.getTotalPages()
        );
    }

    public Optional<SaleDTO> getSaleById(Long id) {
        return saleRepository.findById(id).map(saleMapper::toDTO);
    }

    public SaleDTO saveSale(SaleDTO saleDTO) {
        Sale sale = saleMapper.toEntity(saleDTO);
        double total = 0.0;
        long quantityProducts = 0;
        List<SaleDetail> details = new ArrayList<>();
        for (SaleDetail detail : sale.getDetails()) {
            Product product = productRepository.findById(detail.getProduct().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + detail.getProduct().getId()));
            detail.setProduct(product);
            detail.setUnitPrice(product.getPrice());
            detail.setSubtotal(product.getPrice() * detail.getQuantity());
            detail.setSale(sale);
            total += detail.getSubtotal();
            quantityProducts += detail.getQuantity();
            details.add(detail);
        }
        sale.setDetails(details);
        sale.setTotal(total);
        sale.setQuantityProducts(quantityProducts);
        Sale saved = saleRepository.save(sale);
        return saleMapper.toDTO(saved);
    }

    public SaleDTO updateSale(Long id, SaleDTO saleDTO) {
        Sale existing = saleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Venta no encontrada"));
        saleMapper.updateEntityFromDTO(saleDTO, existing);
        Sale saved = saleRepository.save(existing);
        return saleMapper.toDTO(saved);
    }

    // Eliminar venta
    public void deleteSale(Long id) {
        saleRepository.deleteById(id);
    }
}
