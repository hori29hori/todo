package com.example.todo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.todo.entity.Todo;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoService {

    private final TodoRepository repository;

    public TodoService(TodoRepository repository) {
        this.repository = repository;
    }

    public List<Todo> findAll() {
        return repository.findAll();
    }

    public void insert(Todo todo) {
        todo.setCreatedAt(LocalDate.now());  
        repository.insert(todo);             
    }
    public List<Todo> findToday() {
        return repository.findToday();
    }

    public List<Todo> findSorted() {
        return repository.findSorted();
    }

}


