package org.example.template_architecture.presentation.controller;

import org.example.template_architecture.infrastructure.mock.MockDataStorage;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api")
public class MockDataController {

    // Giả lập API lấy danh sách sản phẩm
    @GetMapping("/products")
    public List<Map<String, Object>> getMockProducts() {
        List<Map<String, Object>> products = new ArrayList<>();
        products.add(createProduct(1, "Laptop Dell XPS 15", 45000000.0));
        products.add(createProduct(2, "Màn hình Dell Ultrasharp 27\"", 12500000.0));
        products.add(createProduct(3, "Bàn phím cơ Logitech MX", 2500000.0));
        products.add(createProduct(4, "Chuột không dây Apple Mouse", 1800000.0));
        return products;
    }

    @GetMapping("/customers")
    public List<Map<String, Object>> getMockCustomers() {
        List<Map<String, Object>> customers = new ArrayList<>();

        // Duyệt qua Map dùng chung để tạo danh sách API
        MockDataStorage.CUSTOMERS.forEach((id, name) -> {
            Map<String, Object> c = new HashMap<>();
            c.put("id", id);
            c.put("name", name);
            customers.add(c);
        });

        return customers;
    }

    private Map<String, Object> createProduct(int id, String name, double price) {
        Map<String, Object> p = new HashMap<>();
        p.put("id", id);
        p.put("name", name);
        p.put("price", price);
        return p;
    }

    private Map<String, Object> createCustomer(int id, String name, String phone) {
        Map<String, Object> c = new HashMap<>();
        c.put("id", id);
        c.put("name", name);
        c.put("phone", phone);
        return c;
    }
}