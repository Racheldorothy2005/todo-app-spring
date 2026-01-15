package com.todo.todoapp.service;

import com.todo.todoapp.entity.Todo;
import com.todo.todoapp.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    // Create Todo
    public Todo createTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    // Get All Todos
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    // Update Completed Status
    public Todo updateTodo(Long id, Todo todo) {
        Todo existing = todoRepository.findById(id).orElseThrow();
        existing.setCompleted(todo.isCompleted());
        return todoRepository.save(existing);
    }

    // Delete Todo
    public void deleteTodo(Long id) {
        todoRepository.deleteById(id);
    }
}