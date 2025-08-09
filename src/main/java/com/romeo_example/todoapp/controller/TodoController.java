package com.romeo_example.todoapp.controller;

import com.romeo_example.todoapp.model.TodoItem;
import com.romeo_example.todoapp.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TodoController {
    @Autowired
    private TodoService todoService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("todo", new TodoItem());
        model.addAttribute("todos", todoService.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String addTodo(@ModelAttribute("toDo") TodoItem todo) {
        todoService.save(todo);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String deleteToDo(@PathVariable Long id) {
        todoService.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        TodoItem todo = todoService.findById(id);
        model.addAttribute("todo", todo);
        return "edit";
    }

    @PostMapping("/update")
    public String updateTodo(@ModelAttribute TodoItem todo) {
        todoService.save(todo);
        return "redirect:/";
    }
}

