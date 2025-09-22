package service;

import model.Basket;
import model.Item;
import tax.TaxCalculator;

public class Receipt {
    private final Basket basket;
    private final TaxCalculator taxCalculator;

    public Receipt(Basket basket, TaxCalculator taxCalculator) {
        this.basket = basket;
        this.taxCalculator = taxCalculator;
    }

    public double getTotalSalesTaxes() {
        return basket.getItems().stream()
                .mapToDouble(item -> taxCalculator.calcTotal(item) * item.getQuantity())
                .sum();
    }

    public double getTotalAmount() {
        return basket.getItems().stream()
                .mapToDouble(item -> (item.getPrice() + taxCalculator.calcTotal(item)) * item.getQuantity())
                .sum();
    }

    public void printReceipt() {
        for (Item item : basket.getItems()) {
            double tax = taxCalculator.calcTotal(item);
            double totalPrice = (item.getPrice() + tax) * item.getQuantity();
            System.out.printf("%d %s: %.2f%n", item.getQuantity(), item.getName(), totalPrice);
        }
        System.out.printf("Sales Taxes: %.2f%n", getTotalSalesTaxes());
        System.out.printf("Total: %.2f%n", getTotalAmount());
    }
}
