package com.Firstproject.ProductApi.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
@Data
@Entity
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name="productid", referencedColumnName = "id",nullable = false)
    private Product product;
    private int quantity;
    private LocalDate data;

}
