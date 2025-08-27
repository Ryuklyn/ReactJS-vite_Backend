package com.spendsmart.spendsmart.restcontroller;


import com.spendsmart.spendsmart.model.UserProfile;
import com.spendsmart.spendsmart.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/userprofile")
@CrossOrigin(origins = "http://localhost:5173/")
public class UserProfileController {

    @Autowired
    private UserProfileRepository upRepo;

    @GetMapping("/getAlluserprofile")
    public List<UserProfile> getAllUserProfile(){
        return upRepo.findAll();
    }

    @PostMapping("/create")
    public UserProfile addUserProfile(@RequestBody UserProfile up){
        return upRepo.save(up);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<UserProfile> updateUserProfile(@PathVariable int id, @RequestBody UserProfile updated) {
        return upRepo.findById(id)
                .map(user -> {
                    user.setFullname(updated.getFullname());
                    user.setPhone(updated.getPhone());
                    user.setLocation(updated.getLocation());
                    user.setImage(updated.getImage());
                    user.setDate(updated.getDate());
                    user.setGender(updated.getGender());
                    return ResponseEntity.ok(upRepo.save(user));
                })
                .orElse(ResponseEntity.notFound().build());
    }

}
