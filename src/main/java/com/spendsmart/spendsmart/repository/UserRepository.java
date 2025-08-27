package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmail(String email);


}
