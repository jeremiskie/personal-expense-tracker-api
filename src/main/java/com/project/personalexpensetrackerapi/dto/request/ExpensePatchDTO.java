package com.project.personalexpensetrackerapi.dto.request;

import com.project.personalexpensetrackerapi.entity.ExpenseCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpensePatchDTO {
    @DecimalMin(value = "0.1", message = "Amount must be greater than zero")
    private BigDecimal amount;

    @Size(max = 255, message = "Description must be at most 255 characters")
    private String description;

    private ExpenseCategory category;

    private LocalDate date;
}
