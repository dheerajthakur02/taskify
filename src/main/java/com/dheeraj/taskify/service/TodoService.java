package com.dheeraj.taskify.service;

import com.dheeraj.taskify.dto.TodoRequest;
import com.dheeraj.taskify.dto.TodoResponse;
import com.dheeraj.taskify.entity.Todo;
import java.util.*;

public interface TodoService {
    TodoResponse createTodo(TodoRequest todo);
    List<TodoResponse> getAllTodos();
    TodoResponse getTodoById(Long id);
    TodoResponse updateTodo(Long id, TodoRequest todoRequest);
    void deleteTodo(Long id);
}
