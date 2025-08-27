package com.spendsmart.spendsmart.restcontroller;

import com.spendsmart.spendsmart.model.ExpenseCategory;
import com.spendsmart.spendsmart.model.IncomeCategory;
import com.spendsmart.spendsmart.repository.ExcategoryRepository;
import com.spendsmart.spendsmart.repository.IncategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@CrossOrigin (origins = "http://localhost:5173/")
public class CategoryController {

    @Autowired
    private IncategoryRepository inRepo;

    @Autowired
    private ExcategoryRepository exRepo;

    //Get all income category
    @GetMapping("/getAllIncat")
    public List<IncomeCategory> getAllIncat(){
        return inRepo.findAll();
    }

    //Get all expense category
    @GetMapping("/getAllExcat")
    public List<ExpenseCategory> getAllExcat(){
        return exRepo.findAll();
    }

    //Add Income Category
    @PostMapping("/addIncat")
    public IncomeCategory createIncat(@RequestBody IncomeCategory incat){
        return inRepo.save(incat);
    }

    //Add Expense Category
    @PostMapping("/addExcat")
    public ExpenseCategory createExcat(@RequestBody ExpenseCategory excat){
        return exRepo.save(excat);
    }
    @PutMapping("/updateIncat/{id}")
    public IncomeCategory updateIncat(@PathVariable int id, @RequestBody IncomeCategory incatDetails) {
        IncomeCategory incat = inRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Income category not found with id " + id));
        incat.setIncategory(incatDetails.getIncategory());
        return inRepo.save(incat);
    }

    @PutMapping("/updateExcat/{id}")
    public ExpenseCategory updateExcat(@PathVariable int id, @RequestBody ExpenseCategory excatDetails) {
        ExpenseCategory excat = exRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense category not found with id " + id));
        excat.setExcategory(excatDetails.getExcategory());
        return exRepo.save(excat);
    }

    // --- Delete category ---
    @DeleteMapping("/deleteIncat/{id}")
    public String deleteIncat(@PathVariable int id) {
        inRepo.deleteById(id);
        return "Income category deleted with id " + id;
    }

    @DeleteMapping("/deleteExcat/{id}")
    public String deleteExcat(@PathVariable int id) {
        exRepo.deleteById(id);
        return "Expense category deleted with id " + id;
    }
}
