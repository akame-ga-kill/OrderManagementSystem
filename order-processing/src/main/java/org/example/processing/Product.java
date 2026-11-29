package org.example.processing;

import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public abstract class Product {

    private final String name;
    private final double price;

    public abstract String getCategory();

    @Override
    public String toString() {
        return getCategory() + " | " + name
                + " | " + price + " грн";
    }
}