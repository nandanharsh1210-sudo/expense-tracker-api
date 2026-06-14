package com.harsh.expense_tracker.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;

import com.harsh.expense_tracker.dto.DashboardResponse;
import com.harsh.expense_tracker.dto.ExpenseRequest;
import com.harsh.expense_tracker.dto.ExpenseResponse;
import com.harsh.expense_tracker.dto.TotalExpenseResponse;

public interface ExpenseService {

    ExpenseResponse addExpense(
            ExpenseRequest request,
            String email
    );

    List<ExpenseResponse> getAllExpenses(
            String email
    );

    List<ExpenseResponse> getExpensesByCategory(
            String email,
            String category
    );

    List<ExpenseResponse> getExpensesByDateRange(
            String email,
            LocalDate start,
            LocalDate end
    );

    List<ExpenseResponse> searchExpenses(
            String email,
            String keyword
    );

    TotalExpenseResponse getTotalExpenses(
            String email
    );

    DashboardResponse getDashboardStats(
            String email
    );

    Page<ExpenseResponse> getExpensesWithPagination(
            String email,
            int page,
            int size,
            String sortBy
    );

    ExpenseResponse updateExpense(
            Long id,
            ExpenseRequest request
    );

    void deleteExpense(Long id);
}