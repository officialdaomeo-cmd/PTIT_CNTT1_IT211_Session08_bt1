package org.example.b1.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.example.b1.entity.InventoryLog;
import org.example.b1.repository.InventoryLogRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    @AfterReturning("""
        execution(* org.example.b1.service.ProductService.stockIn(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_IN")
                .detail("""
                    User: %s performed STOCK_IN successfully.
                    Quantity changed: %d
                    SKU: %s
                    """.formatted(username, quantity, sku))
                .build();

        logRepository.save(log);
    }

    @AfterReturning("""
        execution(* org.example.b1.service.ProductService.stockOut(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action("STOCK_OUT")
                .detail("""
                    User: %s performed STOCK_OUT successfully.
                    Quantity changed: %d
                    SKU: %s
                    """.formatted(username, quantity, sku))
                .build();

        logRepository.save(log);
    }
}