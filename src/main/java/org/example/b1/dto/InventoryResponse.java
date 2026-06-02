package org.example.b1.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InventoryResponse {

    private Integer totalQuantity;

    private Double totalValue;
}
