package com.retail.supplier.products.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ProductDTO {

    private String productId;
    private String name;
    private String description;
    private double price;
}
