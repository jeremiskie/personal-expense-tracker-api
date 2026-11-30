package com.project.personalexpensetrackerapi.controller;

import com.project.personalexpensetrackerapi.dto.request.ExpenseRequestDTO;
import com.project.personalexpensetrackerapi.dto.request.ExpensePatchDTO;
import com.project.personalexpensetrackerapi.dto.response.ExpenseResponseDTO;
import com.project.personalexpensetrackerapi.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    @PostMapping("/create")
    public ResponseEntity<ExpenseResponseDTO> createExpense(@RequestBody ExpenseRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(expenseService.createExpense(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDTO> getIdExpense(@PathVariable Long id) {
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }

    @GetMapping
    public ResponseEntity<List> getExpense() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    @PatchMapping("/patch/{id}")
    public ResponseEntity<ExpenseResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody ExpensePatchDTO request) {

        return ResponseEntity.ok(expenseService.update(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpenseById(id);
        return ResponseEntity.noContent().build();
    }
}
