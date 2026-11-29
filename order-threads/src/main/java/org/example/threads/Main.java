package org.example.threads;

import org.example.processing.Product;
import org.example.processing.Electronics;
import org.example.processing.Clothing;
import org.example.storage.OrderStorage;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ProductGenerator generator =
                new ProductGenerator();

        OrderStorage<Product> storage =
                new OrderStorage<>();

        ThreadManager manager =
                new ThreadManager(storage);

        List<Product> products =
                generator.generateProducts(10);

        System.out.println(
                "===== ЗГЕНЕРОВАНІ ЗАМОВЛЕННЯ =====");

        // Посилання на метод
        products.forEach(System.out::println);

        System.out.println(
                "\n===== ЕЛЕКТРОНІКА =====");

        // Лямбда-вираз для фільтрації
        products.stream()
                .filter(p -> p instanceof Electronics)
                .forEach(System.out::println);

        System.out.println(
                "\n===== ОДЯГ =====");

        products.stream()
                .filter(p -> p instanceof Clothing)
                .forEach(System.out::println);

        System.out.println(
                "\n===== ОБРОБКА ЗАМОВЛЕНЬ =====");

        try {

            manager.processOrders(products);

            System.out.println(
                    "\n===== ЗБЕРЕЖЕНІ ЗАМОВЛЕННЯ =====");

            storage.getAll()
                    .forEach(System.out::println);

            System.out.println(
                    "\nКількість оброблених замовлень: "
                            + storage.getCount());

            System.out.printf(
                    "Загальна вартість: %.2f грн%n",
                    storage.getTotalPrice());

            System.out.println(
                    "Обробку замовлень завершено!");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Обробку перервано!");
        }
    }
}