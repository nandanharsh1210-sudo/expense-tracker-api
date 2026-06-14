package com.harsh.expense_tracker.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.harsh.expense_tracker.dto.DashboardResponse;
import com.harsh.expense_tracker.dto.ExpenseRequest;
import com.harsh.expense_tracker.dto.ExpenseResponse;
import com.harsh.expense_tracker.dto.TotalExpenseResponse;
import com.harsh.expense_tracker.service.ExpenseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping
    public ExpenseResponse addExpense(
            @Valid @RequestBody ExpenseRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        return expenseService.addExpense(
                request,
                email
        );
    }

    @GetMapping
    public List<ExpenseResponse> getAllExpenses(
            Authentication authentication
    ) {

        String email = authentication.getName();

        return expenseService.getAllExpenses(email);
    }

    @GetMapping("/category/{category}")
    public List<ExpenseResponse> getExpensesByCategory(
            @PathVariable String category,
            Authentication authentication
    ) {

        String email = authentication.getName();

        return expenseService.getExpensesByCategory(
                email,
                category
        );
    }

    @GetMapping("/date-range")
    public List<ExpenseResponse> getExpensesByDateRange(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end,
            Authentication authentication
    ) {

        String email = authentication.getName();

        return expenseService.getExpensesByDateRange(
                email,
                start,
                end
        );
    }

    @GetMapping("/search")
    public List<ExpenseResponse> searchExpenses(
            @RequestParam String keyword,
            Authentication authentication
    ) {

        String email = authentication.getName();

        return expenseService.searchExpenses(
                email,
                keyword
        );
    }

    @GetMapping("/total")
    public TotalExpenseResponse getTotalExpenses(
            Authentication authentication
    ) {

        String email = authentication.getName();

        return expenseService.getTotalExpenses(email);
    }

    @GetMapping("/dashboard")
    public DashboardResponse getDashboardStats(
            Authentication authentication
    ) {

        String email = authentication.getName();

        return expenseService.getDashboardStats(email);
    }

    @GetMapping("/paged")
    public Page<ExpenseResponse> getExpensesWithPagination(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam String sortBy,
            Authentication authentication
    ) {

        String email = authentication.getName();

        return expenseService.getExpensesWithPagination(
                email,
                page,
                size,
                sortBy
        );
    }

    @PutMapping("/{id}")
    public ExpenseResponse updateExpense(
            @PathVariable Long id,
            @Valid @RequestBody ExpenseRequest request
    ) {

        return expenseService.updateExpense(
                id,
                request
        );
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(
            @PathVariable Long id
    ) {

        expenseService.deleteExpense(id);

        return "Expense Deleted Successfully";
    }
}