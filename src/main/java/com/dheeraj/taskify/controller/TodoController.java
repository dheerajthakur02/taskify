package com.dheeraj.taskify.controller;

import com.dheeraj.taskify.dto.TodoRequest;
import com.dheeraj.taskify.dto.TodoResponse;
import com.dheeraj.taskify.entity.Todo;
import com.dheeraj.taskify.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    // Constructor Injection
    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }



    @PostMapping
    public TodoResponse createTodo(@RequestBody  TodoRequest todoRequest){
       return todoService.createTodo(todoRequest);

    }

    @GetMapping
    public List<TodoResponse> getAllTodos() {
        return todoService.getAllTodos();
    }


    @GetMapping("/{id}")
    public TodoResponse getTodoById(@PathVariable Long id) {
        return todoService.getTodoById(id);
    }


    @PutMapping("/{id}")
    public TodoResponse updateTodo(@PathVariable Long id, @RequestBody TodoRequest todo) {
        return todoService.updateTodo(id, todo);
    }


    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
    }
}