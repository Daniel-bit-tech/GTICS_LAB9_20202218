package com.example.lab09_cliente.DTOS;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {
    private Integer productId;
    private String productName;
    private SupplierDto supplier;
    private CategoryDto category;
}
