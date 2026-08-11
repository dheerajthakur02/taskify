package com.dheeraj.taskify.repository;

import com.dheeraj.taskify.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo,Long>{
}
