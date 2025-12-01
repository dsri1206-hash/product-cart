package com.Firstproject.ProductApi.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;
@Data
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String brand;
    private String description;
    private double price;
    private String category;
    private int stockQuantity;
    private boolean productAvailable;
    private LocalDate releaseDate;
    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;


}
