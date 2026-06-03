package com.finance.tracker.controller;

import com.finance.tracker.model.SavingsGoal;
import com.finance.tracker.repository.SavingsGoalRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/savings-goals")
@CrossOrigin(origins = "http://localhost:4200")
public class SavingsGoalController {

    private final SavingsGoalRepository repository;

    public SavingsGoalController(SavingsGoalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<SavingsGoal> getAllGoals() {
        return repository.findAll();
    }

    @PostMapping
    public SavingsGoal createGoal(@RequestBody SavingsGoal goal) {
        return repository.save(goal);
    }

    @PutMapping("/{id}")
    public SavingsGoal updateGoal(@PathVariable UUID id, @RequestBody SavingsGoal goalDetails) {
        goalDetails.setId(id);
        return repository.save(goalDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteGoal(@PathVariable UUID id) {
        repository.deleteById(id);
    }
}