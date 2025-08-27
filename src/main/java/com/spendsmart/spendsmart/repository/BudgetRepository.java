package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.model.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BudgetRepository extends JpaRepository<Budget, Integer> {
}
