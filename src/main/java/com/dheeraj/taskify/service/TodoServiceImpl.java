package com.dheeraj.taskify.service;

import com.dheeraj.taskify.dto.TodoRequest;
import com.dheeraj.taskify.dto.TodoResponse;
import com.dheeraj.taskify.entity.Todo;
import com.dheeraj.taskify.entity.User;
import com.dheeraj.taskify.exception.ResourceNotFoundException;
import com.dheeraj.taskify.repository.TodoRepository;
import com.dheeraj.taskify.security.SecurityUtil;
import com.dheeraj.taskify.util.TodoMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoServiceImpl implements TodoService{
    private final TodoRepository todoRepository;
    public TodoServiceImpl(TodoRepository todoRepository){
        this.todoRepository=todoRepository;
    }

    @Override
    public TodoResponse createTodo(TodoRequest todoRequest){
        Todo todo = TodoMapper.toEntity(todoRequest);
        User currentUser = SecurityUtil.getCurrentUser();
        todo.setUser(currentUser);
        Todo createdObject= todoRepository.save(todo);
       return TodoMapper.toResponse(createdObject);
    }
    @Override
    public List<TodoResponse> getAllTodos() {
        User currentUser = SecurityUtil.getCurrentUser();

        List<Todo> todos = todoRepository.findByUser(currentUser);
        List<TodoResponse> todoResponses = new ArrayList<>();
        for(Todo todo:todos){
            todoResponses.add(TodoMapper.toResponse(todo));
        }
        return todoResponses;
    }

    @Override
    public TodoResponse getTodoById(Long id) {
        User currentUser = SecurityUtil.getCurrentUser();

        Todo todo = todoRepository
                .findByIdAndUser(id, currentUser)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Todo not found"));
            return TodoMapper.toResponse(todo);
    }
    @Override
    public TodoResponse updateTodo(Long id, TodoRequest todoRequest) {
        Todo existingTodo = todoRepository.findById(id).orElseThrow(()-> new RuntimeException("Todo not found!"));

        existingTodo.setTitle(todoRequest.getTitle());
        existingTodo.setDescription(todoRequest.getDescription());
        existingTodo.setCompleted(todoRequest.isCompleted());
        Todo updatedTodo=  todoRepository.save(existingTodo);
        return TodoMapper.toResponse(updatedTodo);
    }

    @Override
    public void deleteTodo(Long id) {
        Todo existingTodo = todoRepository.findById(id).orElseThrow(()-> new RuntimeException("Todo not found!"));
          todoRepository.delete(existingTodo);
    }

}
