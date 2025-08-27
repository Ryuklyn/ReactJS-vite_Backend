package com.spendsmart.spendsmart.restcontroller;

import com.spendsmart.spendsmart.model.Notification;
import com.spendsmart.spendsmart.model.Transaction;
import com.spendsmart.spendsmart.repository.NotificationRepository;
import com.spendsmart.spendsmart.repository.TransactionRepository;
import com.spendsmart.spendsmart.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transaction")
@CrossOrigin(origins = "http://localhost:5173/")
public class TransactionController {

    @Autowired
    private TransactionRepository tRepo;

    @Autowired
    private NotificationRepository nRepo;

    //GetALlTranasction
    @GetMapping("/getAll")
    public List<Transaction> getAllTransactions(){
        return tRepo.findAll();
    }

    //GetTrans by id
    @GetMapping("/{id}")
    public Optional<Transaction> getTransactionById(@PathVariable int id){
        return tRepo.findById(id);
    }

    //Create a new Tranaction
    @PostMapping("/create")
    public Transaction createTransaction(@RequestBody Transaction transaction){

//        return tRepo.save(transaction);
        Transaction saved = tRepo.save(transaction);
        nRepo.save(new Notification("Transaction created: " + saved.getTitle()));
        return saved;
    }
    // 🔹 Update existing transaction
    @PutMapping("/update/{id}")
    public Transaction updateTransaction(@PathVariable int id, @RequestBody Transaction transactionDetails) {
        return tRepo.findById(id)
                .map(transaction -> {
                    transaction.setTitle(transactionDetails.getTitle());
                    transaction.setAmount(transactionDetails.getAmount());
                    transaction.setType(transactionDetails.getType());
                    return tRepo.save(transaction);
                })
                .orElseThrow(() -> new RuntimeException("Transaction not found with id " + id));
    }

    // 🔹 Delete transaction
    @DeleteMapping("/delete/{id}")
    public String deleteTransaction(@PathVariable int id) {
//        tRepo.deleteById(id);
//        return "Transaction with id " + id + " deleted successfully!";
        tRepo.deleteById(id);
        nRepo.save(new Notification("Transaction with id " + id + " deleted."));
        return "Transaction deleted.";
    }
}
