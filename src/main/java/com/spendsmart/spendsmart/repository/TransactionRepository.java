package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
}
