package org.example.threads;

import org.example.processing.Product;
import org.example.processing.OrderProcessor;
import org.example.processing.InvalidOrderException;
import org.example.storage.OrderStorage;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ThreadManager {

    private final OrderStorage<Product> storage;

    public ThreadManager(OrderStorage<Product> storage) {
        this.storage = storage;
    }

    private void processOrder(Product product) {

        try {

            OrderProcessor<Product> processor =
                    new OrderProcessor<>(product);

            Product processedProduct = processor.process();

            Thread.sleep(200);

            storage.save(processedProduct);

        } catch (InvalidOrderException e) {

            System.out.println(
                    "Помилка замовлення: " + e.getMessage());

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Потік перервано!");
        }
    }

    public void processOrders(List<Product> products)
            throws InterruptedException {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {

            // Посилання на метод
            products.forEach(product -> {

                // Лямбда-вираз для створення завдання
                Runnable task = () -> processOrder(product);

                executor.submit(task);
            });

        } finally {

            executor.shutdown();
        }

        try {

            if (!executor.awaitTermination(
                    1, TimeUnit.MINUTES)) {

                executor.shutdownNow();

                throw new IllegalStateException(
                        "Час обробки замовлень вичерпано!");
            }

        } catch (InterruptedException e) {

            executor.shutdownNow();
            throw e;
        }
    }
}