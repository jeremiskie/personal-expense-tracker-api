package com.project.personalexpensetrackerapi.mapper;

import com.project.personalexpensetrackerapi.dto.request.ExpenseRequestDTO;
import com.project.personalexpensetrackerapi.dto.response.ExpenseResponseDTO;
import com.project.personalexpensetrackerapi.entity.Expense;
import org.springframework.stereotype.Component;

@Component
public class ExpenseMapper {

    // DTO to Entity
    public Expense toExpenseRequest(ExpenseRequestDTO request) {
        Expense expense = new Expense();

        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setCategory(request.getCategory());
        expense.setDate(request.getDate());

        return expense;
    }

    // ENTITY to DTO
    public ExpenseResponseDTO toExpenseResponse(Expense expense) {
        return new ExpenseResponseDTO(
                expense.getId(),
                expense.getAmount(),
                expense.getDescription(),
                expense.getCategory(),
                expense.getDate()
        );
    }
}
