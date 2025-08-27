package com.spendsmart.spendsmart.repository;

import com.spendsmart.spendsmart.model.ToDoList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoListRepository extends JpaRepository<ToDoList, Integer> {
}
