package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.demo.dao.TaskDAO;
import com.demo.models.Task;

@Controller
public class TaskController {

    @Autowired
    TaskDAO dao;

    @RequestMapping("/")
    public String index() {
        return "index";
    }

    @RequestMapping("/home")
    public String home(Model model) {
        model.addAttribute("list", dao.getActiveTasks());
        return "home";
    }

    @PostMapping("/addTask")
    public String addTask(Task t) {
        dao.addTask(t);
        return "redirect:/home";
    }


    @RequestMapping("/completeTask/{id}")
    public String complete(@PathVariable int id) {
        dao.completeTask(id);
        return "redirect:/home";
    }

    @RequestMapping("/history")
    public String history(Model model) {
        model.addAttribute("history", dao.getCompletedTasks());
        return "history";
    }
}
