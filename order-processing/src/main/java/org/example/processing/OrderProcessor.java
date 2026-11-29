package org.example.processing;

import org.example.processing.internal.OrderValidator;

public class OrderProcessor<T extends Product> {

    private final T product;

    public OrderProcessor(T product) {
        this.product = product;
    }

    public T getProduct() {
        return product;
    }

    public T process()
            throws InvalidOrderException {

        OrderValidator.validate(product);

        System.out.println(
                "[" + Thread.currentThread().getName()
                        + "] Обробка: " + product.getName());

        return product;
    }
}