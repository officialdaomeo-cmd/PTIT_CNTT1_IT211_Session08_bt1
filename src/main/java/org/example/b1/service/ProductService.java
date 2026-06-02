package org.example.b1.service;

import lombok.RequiredArgsConstructor;
import org.example.b1.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        int updated = productRepository.updateQuantity(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm");

        }
    }
    public void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException(
                    "Không đủ hàng trong kho hoặc SKU không tồn tại"
            );
        }
    }
    public void deleteProduct(
            Long id,
            String username,
            String role
    ) {
        productRepository.deleteById(id);
    }


}