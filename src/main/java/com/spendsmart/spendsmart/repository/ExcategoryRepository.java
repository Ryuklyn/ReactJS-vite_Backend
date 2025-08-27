package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.model.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExcategoryRepository extends JpaRepository<ExpenseCategory, Integer> {
}
