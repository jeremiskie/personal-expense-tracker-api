package com.project.personalexpensetrackerapi.controller;

import com.project.personalexpensetrackerapi.dto.request.ExpenseRequest;
import com.project.personalexpensetrackerapi.dto.response.ExpenseResponse;
import com.project.personalexpensetrackerapi.service.ExpenseService;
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
    public ResponseEntity<ExpenseResponse> createExpense(@RequestBody ExpenseRequest request) {
        ExpenseResponse create = expenseService.createExpense(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(create);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getIdExpense(@PathVariable Long id) {
        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }

    @GetMapping
    public ResponseEntity<List> getExpense() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }
}
