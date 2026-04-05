package com.example.todo.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoService;

@Controller
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    // 一覧画面
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("todoList", service.findAll());
        return "index";
    }

    // タスク追加画面
    @GetMapping("/add")
    public String addForm() {
        return "add";
    }

    // タスク追加処理（これだけでOK）
    @PostMapping("/add")
    public String addTask(
            @RequestParam("user") String user,
            @RequestParam("deadline") String deadline,
            @RequestParam("content") String content
    ) {

        Todo todo = new Todo();
        todo.setUser(user);
        todo.setDeadline(LocalDate.parse(deadline));
        todo.setContent(content);
        todo.setCreatedAt(LocalDate.now());

        service.insert(todo);  // ← repository ではなく service を呼ぶ

        return "redirect:/";
    }

    // 今日のタスク
    @GetMapping("/today")
    public String today(Model model) {
        model.addAttribute("todoList", service.findToday());
        return "index";
    }

    // 期限短い順
    @GetMapping("/sort")
    public String sort(Model model) {
        model.addAttribute("todoList", service.findSorted());
        return "index";
    }
}

