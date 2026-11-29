package org.example.threads;

import org.example.processing.*;
import org.example.storage.OrderStorage;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class OrderSystemTest {

    private Electronics createElectronics() {

        return Electronics.builder()
                .name("Laptop")
                .price(20000)
                .brand("Lenovo")
                .warranty(24)
                .build();
    }

    private Clothing createClothing() {

        return Clothing.builder()
                .name("Jacket")
                .price(2000)
                .size("L")
                .color("Black")
                .build();
    }

    @Test
    void testElectronicsBuilder() {

        Electronics product = createElectronics();

        assertEquals("Laptop", product.getName());
        assertEquals("Lenovo", product.getBrand());
        assertEquals(24, product.getWarranty());
    }

    @Test
    void testClothingBuilder() {

        Clothing product = createClothing();

        assertEquals("Jacket", product.getName());
        assertEquals("L", product.getSize());
    }

    @Test
    void testElectronicsProcessing()
            throws InvalidOrderException {

        Electronics product = createElectronics();

        OrderProcessor<Electronics> processor =
                new OrderProcessor<>(product);

        assertSame(product, processor.process());
    }

    @Test
    void testClothingProcessing()
            throws InvalidOrderException {

        Clothing product = createClothing();

        OrderProcessor<Clothing> processor =
                new OrderProcessor<>(product);

        assertSame(product, processor.process());
    }

    @Test
    void testInvalidPrice() {

        Electronics product = Electronics.builder()
                .name("Laptop")
                .price(-100)
                .build();

        OrderProcessor<Electronics> processor =
                new OrderProcessor<>(product);

        assertThrows(
                InvalidOrderException.class,
                processor::process);
    }

    @Test
    void testNullProduct() {

        OrderProcessor<Product> processor =
                new OrderProcessor<>(null);

        assertThrows(
                InvalidOrderException.class,
                processor::process);
    }

    @Test
    void testEmptyName() {

        Clothing product = Clothing.builder()
                .name("")
                .price(1000)
                .build();

        OrderProcessor<Clothing> processor =
                new OrderProcessor<>(product);

        assertThrows(
                InvalidOrderException.class,
                processor::process);
    }

    @Test
    void testStorage() {

        OrderStorage<Product> storage =
                new OrderStorage<>();

        storage.save(createElectronics());
        storage.save(createClothing());

        assertEquals(2, storage.getCount());

        assertEquals(
                22000.0,
                storage.getTotalPrice(), 0.001);
    }

    @Test
    void testProductGenerator() {

        ProductGenerator generator =
                new ProductGenerator();

        List<Product> products =
                generator.generateProducts(10);

        assertEquals(10, products.size());

        assertEquals(5, products.stream()
                .filter(p -> p instanceof Electronics)
                .count());

        assertEquals(5, products.stream()
                .filter(p -> p instanceof Clothing)
                .count());
    }

    @Test
    void testMultithreading()
            throws InterruptedException {

        OrderStorage<Product> storage =
                new OrderStorage<>();

        ThreadManager manager =
                new ThreadManager(storage);

        ProductGenerator generator =
                new ProductGenerator();

        manager.processOrders(
                generator.generateProducts(20));

        assertEquals(20, storage.getCount());
    }

    @Test
    void testInvalidOrderProcessing()
            throws InterruptedException {

        OrderStorage<Product> storage =
                new OrderStorage<>();

        ThreadManager manager =
                new ThreadManager(storage);

        Clothing invalid = Clothing.builder()
                .name("Jacket")
                .price(-500)
                .build();

        manager.processOrders(
                List.of(invalid, createElectronics()));

        assertEquals(1, storage.getCount());
    }
}