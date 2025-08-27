package com.spendsmart.spendsmart.restcontroller;

import com.spendsmart.spendsmart.model.Notification;
import com.spendsmart.spendsmart.model.ToDoList;
import com.spendsmart.spendsmart.repository.NotificationRepository;
import com.spendsmart.spendsmart.repository.ToDoListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todolist")
@CrossOrigin(origins =  "http://localhost:5173/")
public class ToDoListController {

    @Autowired
    private ToDoListRepository tdRepo;

    @Autowired
    private NotificationRepository nRepo;

    @GetMapping("/getAlltodo")
    public List<ToDoList> getALlTodoList(){
        return tdRepo.findAll();
    }

//    @PostMapping("/create")
//    public ToDoList addTodoList(@RequestBody ToDoList toDoList){
//        return tdRepo.save(toDoList);
//    }
//    @DeleteMapping("/delete/{id}")
//    public void deleteTask(@PathVariable int id) {
//        tdRepo.deleteById(id);
//    }
// Create a new todo
@PostMapping("/create")
public ToDoList addTodoList(@RequestBody ToDoList toDoList) {
    ToDoList saved = tdRepo.save(toDoList);
    // Create notification
    nRepo.save(new Notification("New To-Do added: " + saved.getDescription())); // assuming you have getTaskName()
    return saved;
}

    // Delete a todo
    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable int id) {
        return tdRepo.findById(id).map(todo -> {
            tdRepo.deleteById(id);
            // Create notification
            nRepo.save(new Notification("To-Do deleted: " + todo.getDescription()));
            return "To-Do with id " + id + " deleted successfully.";
        }).orElseThrow(() -> new RuntimeException("To-Do not found with id " + id));
    }

}
