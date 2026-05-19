package com.example.bai4_ss4.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Product {
    private String productId;
    private String name;
    private double price;
    private int stock;
}
