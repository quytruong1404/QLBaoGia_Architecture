package org.example.template_architecture.infrastructure.mock;

import java.util.Map;

public class MockDataStorage {
    // Dùng Map.of để tạo dữ liệu cố định (Immutable)
    public static final Map<Integer, String> CUSTOMERS = Map.of(
            101, "Nguyễn Văn A",
            102, "Công ty Công nghệ ABC",
            103, "Trần Thị B"
    );
}