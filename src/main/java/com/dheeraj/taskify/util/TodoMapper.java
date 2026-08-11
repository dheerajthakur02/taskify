package com.dheeraj.taskify.util;

import com.dheeraj.taskify.dto.TodoRequest;
import com.dheeraj.taskify.dto.TodoResponse;
import com.dheeraj.taskify.entity.Todo;

public class TodoMapper {
    private  TodoMapper(){

    }
    public static Todo toEntity(TodoRequest todoRequest){
        Todo todo = new Todo();
        todo.setTitle(todoRequest.getTitle());
        todo.setDescription(todoRequest.getDescription());
        todo.setCompleted(todoRequest.isCompleted());

        return todo;
    }
    public static TodoResponse toResponse(Todo todo){
        TodoResponse todoResponse= new TodoResponse();
        todoResponse.setId(todo.getId());
        todoResponse.setTitle(todo.getTitle());
        todoResponse.setDescription(todo.getDescription());
       return todoResponse;
    }
}
