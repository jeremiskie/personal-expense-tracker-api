package com.project.personalexpensetrackerapi.dto.response;

import com.project.personalexpensetrackerapi.entity.ExpenseCategory;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class ExpenseResponseDTO {
    private Long id;
    private BigDecimal amount;
    private String description;
    private ExpenseCategory category;
    private LocalDate date;
}
