package com.lab1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ProductDAO {
    private static final List<Product> productList = new ArrayList<>();
    private static final AtomicInteger idCounter = new AtomicInteger(1);

    static {
        productList.add(new Product(idCounter.getAndIncrement(), "Laptop Dell", 1500, "RAM 16GB, SSD 512"));
        productList.add(new Product(idCounter.getAndIncrement(), "Chuột Logitech", 25, "Không dây"));
    }

    public List<Product> getAll() {
        return new ArrayList<>(productList);
    }

    public Product getById(int id) {
        for (Product p : productList) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public void add(Product p) {
        p.setId(idCounter.getAndIncrement());
        productList.add(p);
    }

    public void update(Product p) {
        Product existing = getById(p.getId());
        if (existing != null) {
            existing.setName(p.getName());
            existing.setPrice(p.getPrice());
            existing.setDescription(p.getDescription());
        }
    }

    public void delete(int id) {
        productList.removeIf(p -> p.getId() == id);
    }
}