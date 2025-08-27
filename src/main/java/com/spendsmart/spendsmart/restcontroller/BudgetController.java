package com.spendsmart.spendsmart.restcontroller;

import com.spendsmart.spendsmart.model.Budget;
import com.spendsmart.spendsmart.model.Notification;
import com.spendsmart.spendsmart.repository.BudgetRepository;
import com.spendsmart.spendsmart.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budget")
@CrossOrigin(origins = "http://localhost:5173/")
public class BudgetController {

    @Autowired
    private BudgetRepository bRepo;

    @Autowired
    private NotificationRepository nRepo;

    @GetMapping("/getAll")
    public List<Budget> getAllBudget(){
        return bRepo.findAll();
    }

    @PostMapping("/add")
    public Budget addBudget(@RequestBody Budget bd){

//        return bRepo.save(bd);
        Budget saved = bRepo.save(bd);
        nRepo.save(new Notification("Budget created for category ID: " + bd.getCategoryId()));
        return saved;

    }

    // ✅ Update existing Budget
    @PutMapping("/update/{id}")
    public Budget updateBudget(@PathVariable int id, @RequestBody Budget bd) {
        return bRepo.findById(id).map(existing -> {
            existing.setCategoryId(bd.getCategoryId());
            existing.setAllocated(bd.getAllocated());
            existing.setSpent(bd.getSpent());
            existing.setType(bd.getType());
            return bRepo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Budget not found with id " + id));
    }

    // ✅ Delete Budget
//    @DeleteMapping("/delete/{id}")
//    public String deleteBudget(@PathVariable int id) {
//        if (bRepo.existsById(id)) {
//            bRepo.deleteById(id);
//            return "Budget with id " + id + " deleted successfully.";
//        } else {
//            throw new RuntimeException("Budget not found with id " + id);
//        }
//    }
    @DeleteMapping("/delete/{id}")
    public String deleteBudget(@PathVariable int id) {
        return bRepo.findById(id).map(budget -> {
            bRepo.deleteById(id); // delete the budget
            // create a notification
            nRepo.save(new Notification("Budget deleted for category ID: " + budget.getCategoryId()));
            return "Budget with id " + id + " deleted successfully.";
        }).orElseThrow(() -> new RuntimeException("Budget not found with id " + id));
    }

}
