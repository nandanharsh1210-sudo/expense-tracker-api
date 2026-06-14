package com.harsh.expense_tracker.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.harsh.expense_tracker.dto.DashboardResponse;
import com.harsh.expense_tracker.dto.ExpenseRequest;
import com.harsh.expense_tracker.dto.ExpenseResponse;
import com.harsh.expense_tracker.dto.TotalExpenseResponse;
import com.harsh.expense_tracker.entity.Expense;
import com.harsh.expense_tracker.entity.User;
import com.harsh.expense_tracker.repository.ExpenseRepository;
import com.harsh.expense_tracker.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;

    @Override
    public ExpenseResponse addExpense(
            ExpenseRequest request,
            String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Expense expense = Expense.builder()
                .title(request.getTitle())
                .amount(request.getAmount())
                .category(request.getCategory())
                .date(LocalDate.now())
                .user(user)
                .build();

        Expense savedExpense =
                expenseRepository.save(expense);

        return ExpenseResponse.builder()
                .id(savedExpense.getId())
                .title(savedExpense.getTitle())
                .amount(savedExpense.getAmount())
                .category(savedExpense.getCategory())
                .build();
    }

    @Override
    public List<ExpenseResponse> getAllExpenses(
            String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return expenseRepository.findByUser(user)
                .stream()
                .map(expense ->
                        ExpenseResponse.builder()
                                .id(expense.getId())
                                .title(expense.getTitle())
                                .amount(expense.getAmount())
                                .category(expense.getCategory())
                                .build()
                )
                .toList();
    }

    @Override
    public List<ExpenseResponse> getExpensesByCategory(
            String email,
            String category
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return expenseRepository
                .findByUserAndCategory(user, category)
                .stream()
                .map(expense ->
                        ExpenseResponse.builder()
                                .id(expense.getId())
                                .title(expense.getTitle())
                                .amount(expense.getAmount())
                                .category(expense.getCategory())
                                .build()
                )
                .toList();
    }

    @Override
    public List<ExpenseResponse> getExpensesByDateRange(
            String email,
            LocalDate start,
            LocalDate end
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return expenseRepository
                .findByUserAndDateBetween(user, start, end)
                .stream()
                .map(expense ->
                        ExpenseResponse.builder()
                                .id(expense.getId())
                                .title(expense.getTitle())
                                .amount(expense.getAmount())
                                .category(expense.getCategory())
                                .build()
                )
                .toList();
    }

    @Override
    public List<ExpenseResponse> searchExpenses(
            String email,
            String keyword
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return expenseRepository
                .findByUserAndTitleContainingIgnoreCase(
                        user,
                        keyword
                )
                .stream()
                .map(expense ->
                        ExpenseResponse.builder()
                                .id(expense.getId())
                                .title(expense.getTitle())
                                .amount(expense.getAmount())
                                .category(expense.getCategory())
                                .build()
                )
                .toList();
    }

    @Override
    public TotalExpenseResponse getTotalExpenses(
            String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        double total = expenseRepository
                .findByUser(user)
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        return TotalExpenseResponse.builder()
                .total(total)
                .build();
    }

    @Override
    public DashboardResponse getDashboardStats(
            String email
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        List<Expense> expenses =
                expenseRepository.findByUser(user);

        double totalExpenses =
                expenses.stream()
                        .mapToDouble(Expense::getAmount)
                        .sum();

        long totalTransactions =
                expenses.size();

        Map<String, Double> categoryTotals =
                expenses.stream()
                        .collect(Collectors.groupingBy(
                                Expense::getCategory,
                                Collectors.summingDouble(
                                        Expense::getAmount
                                )
                        ));

        String topCategory =
                categoryTotals.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .map(Map.Entry::getKey)
                        .orElse("No Expenses");

        return DashboardResponse.builder()
                .totalExpenses(totalExpenses)
                .totalTransactions(totalTransactions)
                .topCategory(topCategory)
                .build();
    }

    @Override
    public Page<ExpenseResponse> getExpensesWithPagination(
            String email,
            int page,
            int size,
            String sortBy
    ) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(sortBy)
                );

        Page<Expense> expensePage =
                expenseRepository.findByUser(
                        user,
                        pageable
                );

        return expensePage.map(expense ->
                ExpenseResponse.builder()
                        .id(expense.getId())
                        .title(expense.getTitle())
                        .amount(expense.getAmount())
                        .category(expense.getCategory())
                        .build()
        );
    }

    @Override
    public ExpenseResponse updateExpense(
            Long id,
            ExpenseRequest request
    ) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found"));

        expense.setTitle(request.getTitle());
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());

        Expense updatedExpense =
                expenseRepository.save(expense);

        return ExpenseResponse.builder()
                .id(updatedExpense.getId())
                .title(updatedExpense.getTitle())
                .amount(updatedExpense.getAmount())
                .category(updatedExpense.getCategory())
                .build();
    }

    @Override
    public void deleteExpense(Long id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Expense not found"));

        expenseRepository.delete(expense);
    }
}