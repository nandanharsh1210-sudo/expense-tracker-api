package com.harsh.expense_tracker.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.harsh.expense_tracker.entity.Expense;
import com.harsh.expense_tracker.entity.User;

public interface ExpenseRepository
        extends JpaRepository<Expense, Long> {

    List<Expense> findByUser(User user);

    Page<Expense> findByUser(
            User user,
            Pageable pageable
    );

    List<Expense> findByUserAndCategory(
            User user,
            String category
    );

    List<Expense> findByUserAndDateBetween(
            User user,
            LocalDate start,
            LocalDate end
    );

    List<Expense> findByUserAndTitleContainingIgnoreCase(
            User user,
            String keyword
    );
}