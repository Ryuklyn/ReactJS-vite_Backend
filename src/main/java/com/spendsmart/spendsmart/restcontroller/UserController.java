package com.spendsmart.spendsmart.restcontroller;//package com.spendsmart.spendsmart.restcontroller;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.spendsmart.spendsmart.model.User;
import com.spendsmart.spendsmart.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository uRepo;

    // Use BCrypt without Spring Security filters
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Get all users
    @GetMapping("/getAll")
    public List<User> getAllUsers() {
        return uRepo.findAll();
    }

    // Add Users (Signup)
    @PostMapping("/signup")
    public User postSignup(@RequestBody User u) {
        // Hash the password before saving
        if (u.getPassword() == null || u.getPassword().isEmpty()) {
            throw new RuntimeException("Password cannot be empty");
        }
        u.setPassword(passwordEncoder.encode(u.getPassword()));
        return uRepo.save(u);
    }

    // Update user
    @PutMapping("/update/{id}")
    public ResponseEntity<User> updateUser(@PathVariable int id, @RequestBody User userDetails) {
        Optional<User> optionalUser = uRepo.findById(id);

        if (optionalUser.isPresent()) {
            User existingUser = optionalUser.get();
            existingUser.setFirstname(userDetails.getFirstname());
            existingUser.setLastname(userDetails.getLastname());
            existingUser.setEmail(userDetails.getEmail());

            // Re-hash password if updated
            if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
                existingUser.setPassword(passwordEncoder.encode(userDetails.getPassword()));
            }

            User updatedUser = uRepo.save(existingUser);
            return ResponseEntity.ok(updatedUser);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete User
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        if (uRepo.existsById(id)) {
            uRepo.deleteById(id);
            return ResponseEntity.ok("User Deleted Successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();

        User existingUser = uRepo.findByEmail(user.getEmail());

        // Compare entered password with hashed one in DB
        if (existingUser != null && passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("firstname", existingUser.getFirstname());
            response.put("lastname", existingUser.getLastname());
            response.put("email", existingUser.getEmail());

            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Invalid email or password");
            return ResponseEntity.status(401).body(response);
        }
    }
}

