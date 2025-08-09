package com.romeo_example.todoapp.service;

import com.romeo_example.todoapp.model.TodoItem;
import com.romeo_example.todoapp.repository.TodoItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    @Autowired    
    private TodoItemRepository repository;

    public List<TodoItem> findAll() {
        return repository.findAll();
    }

    public TodoItem save(TodoItem item) {
        return repository.save(item);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public TodoItem findById(Long id) {
        return repository.findById(id).orElse(null);
    }

}
