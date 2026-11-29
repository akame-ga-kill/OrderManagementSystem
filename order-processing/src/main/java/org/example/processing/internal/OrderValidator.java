package org.example.processing.internal;

import org.example.processing.Product;
import org.example.processing.InvalidOrderException;

public final class OrderValidator {

    private OrderValidator() {
    }

    public static void validate(Product product)
            throws InvalidOrderException {

        if (product == null) {
            throw new InvalidOrderException(
                    "Товар не може бути порожнім!");
        }

        if (product.getName() == null
                || product.getName().isBlank()) {

            throw new InvalidOrderException(
                    "Назва товару відсутня!");
        }

        if (!Double.isFinite(product.getPrice())
                || product.getPrice() <= 0) {

            throw new InvalidOrderException(
                    "Некоректна ціна товару!");
        }
    }
}