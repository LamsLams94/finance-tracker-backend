package com.finance.tracker.controller;

import com.finance.tracker.model.SavingsGoal;
import com.finance.tracker.repository.SavingsGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/savings-goals")
@CrossOrigin(origins = "http://localhost:4200") // Indispensable pour éviter l'erreur CORS
public class SavingsGoalController {

    @Autowired
    private SavingsGoalRepository savingsGoalRepository;

    @GetMapping
    public List<SavingsGoal> getAllGoals() {
        return savingsGoalRepository.findAll();
    }

    @PostMapping
    public SavingsGoal createGoal(@RequestBody SavingsGoal goal) {
        return savingsGoalRepository.save(goal);
    }

    // --- NOUVEAU : MODIFIER UN OBJECTIF ---
    @PutMapping("/{id}")
    public ResponseEntity<SavingsGoal> updateGoal(@PathVariable UUID id, @RequestBody SavingsGoal goalDetails) {
        SavingsGoal goal = savingsGoalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Objectif non trouvé avec l'ID : " + id));

        goal.setName(goalDetails.getName());
        goal.setTargetAmount(goalDetails.getTargetAmount());
        
        SavingsGoal updatedGoal = savingsGoalRepository.save(goal);
        return ResponseEntity.ok(updatedGoal);
    }

    // --- NOUVEAU : SUPPRIMER UN OBJECTIF ---
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGoal(@PathVariable UUID id) {
        savingsGoalRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}