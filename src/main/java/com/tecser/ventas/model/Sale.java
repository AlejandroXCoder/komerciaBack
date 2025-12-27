package com.tecser.ventas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @NotNull
    private Seller seller;

    @NotNull
    private LocalDate date;

    @NotNull
    @Min(0)
    private Double total;

    @NotNull
    private Boolean status;

    @NotNull
    @Min(1)
    private Long quantityProducts;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL)
    private List<SaleDetail> details;
}
