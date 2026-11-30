package com.project.personalexpensetrackerapi.service;

import com.project.personalexpensetrackerapi.dto.request.ExpenseRequestDTO;
import com.project.personalexpensetrackerapi.dto.request.ExpensePatchDTO;
import com.project.personalexpensetrackerapi.dto.response.ExpenseResponseDTO;
import com.project.personalexpensetrackerapi.entity.Expense;
import com.project.personalexpensetrackerapi.mapper.ExpenseMapper;
import com.project.personalexpensetrackerapi.repository.ExpenseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;

    // CREATE
    @Transactional
    public ExpenseResponseDTO createExpense(ExpenseRequestDTO request) {
        Expense expense = expenseMapper.toExpenseRequest(request);
        Expense savedExpense = expenseRepository.save(expense);
        return expenseMapper.toExpenseResponse(savedExpense);
    }

    // GET BY ID
    public ExpenseResponseDTO getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found!"));
        return expenseMapper.toExpenseResponse(expense);
    }

    // GET ALL
    public List<ExpenseResponseDTO> getAllExpenses() {
        return expenseRepository.findAll()
                .stream()
                .map(expenseMapper::toExpenseResponse)
                .toList();
    }


    @Transactional
    // PATCH
    public ExpenseResponseDTO update(Long id, ExpensePatchDTO request) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Expense not found"
                ));

        // Amount
        if (request.getAmount() != null) {
            if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Amount must be greater than zero"
                );
            }

            expense.setAmount(request.getAmount());
        }

        // Description
        if (request.getDescription() != null) {
            if (request.getDescription().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Description cannot be blank"
                );
            }

            expense.setDescription(request.getDescription());
        }

        // Category
        if (request.getCategory() != null) {
            expense.setCategory(request.getCategory());
        }

        // Date
        if (request.getDate() != null) {
            expense.setDate(request.getDate());
        }

        Expense updatedExpense = expenseRepository.save(expense);

        return expenseMapper.toExpenseResponse(updatedExpense);
    }

    // DELETE
    public void deleteExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "expense not found"
                ));
        expenseRepository.delete(expense);
    }
}
