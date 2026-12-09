package com.badmaganth.planner.controller;

import com.badmaganth.planner.model.Task;
import com.badmaganth.planner.repository.TaskRepository;
import com.badmaganth.planner.service.StudyCoachService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;

@Controller
public class TaskController {
    private final TaskRepository repository;
    private final StudyCoachService coach;

    public TaskController(TaskRepository repository, StudyCoachService coach) {
        this.repository = repository; this.coach = coach;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("tasks", repository.findAllByOrderByDueDateAsc());
        model.addAttribute("pending", repository.countByCompleted(false));
        model.addAttribute("completed", repository.countByCompleted(true));
        model.addAttribute("today", LocalDate.now());
        return "index";
    }

    @PostMapping("/tasks")
    public String addTask(@Valid @ModelAttribute Task task, RedirectAttributes redirect) {
        repository.save(task);
        redirect.addFlashAttribute("message", "Task added successfully.");
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/toggle")
    public String toggle(@PathVariable Long id) {
        repository.findById(id).ifPresent(task -> {
            task.setCompleted(!task.isCompleted()); repository.save(task);
        });
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/delete")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id); return "redirect:/";
    }

    @GetMapping("/coach")
    public String coachForm() { return "coach"; }

    @PostMapping("/coach")
    public String generatePlan(@RequestParam String subject, @RequestParam int hours,
                               @RequestParam int days, Model model) {
        model.addAttribute("plan", coach.createPlan(subject, hours, days));
        model.addAttribute("subject", subject);
        return "coach";
    }
}
