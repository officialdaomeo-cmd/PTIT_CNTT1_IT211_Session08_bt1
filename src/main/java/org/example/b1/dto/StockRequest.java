package org.example.b1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class StockRequest {
    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @Positive(message = "Quantity phải lớn hơn 0")
    private Integer quantity;

}
