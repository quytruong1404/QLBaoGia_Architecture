package org.example.template_architecture.infrastructure.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final QuoteJpaRepository quoteJpaRepository;

    @Override
    public void run(String... args) throws Exception {
        // Chỉ thêm dữ liệu nếu bảng đang trống để tránh bị lặp mỗi khi restart
        if (quoteJpaRepository.count() == 0) {
            System.out.println(">>> Đang bắt đầu tạo 10.000 dữ liệu báo giá mẫu...");

            List<QuoteDbEntity> batch = new ArrayList<>();
            int[] mockLeadIds = {101, 102, 103}; // Khớp với MockDataStorage của bạn

            for (int i = 1; i <= 10000; i++) {
                QuoteDbEntity entity = new QuoteDbEntity();
                entity.setQuoteNumber("BG-" + String.format("%05d", i));
                entity.setLeadId(mockLeadIds[i % 3]); // Xoay vòng ID 101, 102, 103
                entity.setQuoteDate(LocalDate.now());
                entity.setValidUntil(LocalDate.now().plusDays(30));
                entity.setGrandTotal(new BigDecimal(1000000 + (i * 1000)));
                entity.setStage("Draft");
                entity.setApprovalStatus("Draft");

                batch.add(entity);

                // Lưu theo từng đợt 500 dòng để không làm tràn bộ nhớ (RAM)
                if (i % 500 == 0) {
                    quoteJpaRepository.saveAll(batch);
                    batch.clear();
                    System.out.println("... Đã tạo xong " + i + " dòng");
                }
            }
            System.out.println(">>> HOÀN THÀNH: Đã tạo 10.000 dữ liệu test!");
        }
    }
}