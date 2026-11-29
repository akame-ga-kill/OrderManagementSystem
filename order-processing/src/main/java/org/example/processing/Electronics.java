package org.example.processing;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Electronics extends Product {

    private final String brand;
    private final int warranty;

    @Builder
    public Electronics(String name, double price,
                       String brand, int warranty) {

        super(name, price);

        this.brand = brand;
        this.warranty = warranty;
    }

    @Override
    public String getCategory() {
        return "Електроніка";
    }
}