package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile,Integer> {
}
