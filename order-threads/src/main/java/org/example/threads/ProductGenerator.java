package org.example.threads;

import com.github.javafaker.Faker;

import org.example.processing.Product;
import org.example.processing.Electronics;
import org.example.processing.Clothing;

import java.util.ArrayList;
import java.util.List;

public class ProductGenerator {

    private final Faker faker = new Faker();

    public Electronics generateElectronics() {

        return Electronics.builder()
                .name(faker.options().option(
                        "Laptop", "Smartphone",
                        "Monitor", "Headphones"))
                .price(faker.number()
                        .numberBetween(1000, 30000))
                .brand(faker.company().name())
                .warranty(faker.number()
                        .numberBetween(12, 37))
                .build();
    }

    public Clothing generateClothing() {

        return Clothing.builder()
                .name(faker.options().option(
                        "T-shirt", "Jacket",
                        "Jeans", "Sweater"))
                .price(faker.number()
                        .numberBetween(300, 5000))
                .size(faker.options().option(
                        "S", "M", "L", "XL"))
                .color(faker.color().name())
                .build();
    }

    public List<Product> generateProducts(int count) {

        List<Product> products = new ArrayList<>();

        for (int i = 0; i < count; i++) {

            if (i % 2 == 0) {
                products.add(generateElectronics());
            } else {
                products.add(generateClothing());
            }
        }

        return products;
    }
}