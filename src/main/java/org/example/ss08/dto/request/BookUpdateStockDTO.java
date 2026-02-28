package org.example.ss08.dto.request;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookUpdateStockDTO {

    @Min(value = 0, message = "Stock must be greater than or equal to 0")
    private int stock;
}
