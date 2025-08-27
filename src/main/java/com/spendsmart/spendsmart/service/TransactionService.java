package com.spendsmart.spendsmart.service;

import com.spendsmart.spendsmart.model.Transaction;
import com.spendsmart.spendsmart.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository trRepo;

    public TransactionService(TransactionRepository transactionRepository) {
        this.trRepo = transactionRepository;
    }

    public Transaction addTransaction(Transaction transaction) {
        return trRepo.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return trRepo.findAll();
    }
}
