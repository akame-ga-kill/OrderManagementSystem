package org.example.storage;

import org.example.processing.Product;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

public class OrderStorage<T extends Product> {

    private final ConcurrentLinkedQueue<T> orders =
            new ConcurrentLinkedQueue<>();

    public void save(T product) {

        orders.add(product);

        System.out.println(
                "[" + Thread.currentThread().getName()
                        + "] Збережено: " + product.getName());
    }

    public List<T> getAll() {
        return List.copyOf(orders);
    }

    public int getCount() {
        return orders.size();
    }

    public double getTotalPrice() {

        return orders.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
}