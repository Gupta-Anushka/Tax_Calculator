package service;

import model.Basket;
import model.Category;
import model.Item;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {
    private static final String REGEX = "(\\d+) (.+) at (\\d+\\.\\d{2})";

    public Basket parse(String[] lines) {
        Basket basket = new Basket();
        Pattern pattern = Pattern.compile(REGEX);

        for (String line : lines) {
            Matcher matcher = pattern.matcher(line.trim());
            if (matcher.matches()) {
                int quantity = Integer.parseInt(matcher.group(1));
                String name = matcher.group(2);
                double price = Double.parseDouble(matcher.group(3));

                boolean imported = name.toLowerCase().contains("imported");
                Category category = classify(name);

                Item item = new Item(quantity, name, price, imported, category);
                basket.addItem(item);
            }
        }
        return basket;
    }

    private Category classify(String name) {
        String lower = name.toLowerCase();
        if (lower.contains("book")) return Category.BOOKS;
        if (lower.contains("chocolate")) return Category.FOOD;
        if (lower.contains("pill")) return Category.MEDICAL;
        return Category.GENERAL;
    }
}
