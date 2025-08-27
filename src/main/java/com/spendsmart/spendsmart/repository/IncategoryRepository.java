package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.model.IncomeCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncategoryRepository extends JpaRepository<IncomeCategory,Integer> {
}
