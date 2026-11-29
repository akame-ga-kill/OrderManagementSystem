package org.example.processing;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Clothing extends Product {

    private final String size;
    private final String color;

    @Builder
    public Clothing(String name, double price,
                    String size, String color) {

        super(name, price);

        this.size = size;
        this.color = color;
    }

    @Override
    public String getCategory() {
        return "Одяг";
    }
}