package com.example.expense.controller;

import com.example.expense.model.Transaction;
import com.example.expense.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*") // Allow requests from our static html if accessed via file://
public class TransactionController {
    
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Transaction>> getUserTransactions(@PathVariable Long userId) {
        return ResponseEntity.ok(transactionService.getTransactionsByUser(userId));
    }

    @PostMapping("/{userId}")
    public ResponseEntity<Transaction> addTransaction(@PathVariable Long userId, @RequestBody Transaction transaction) {
        return ResponseEntity.ok(transactionService.addTransaction(userId, transaction));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats/{userId}")
    public ResponseEntity<Map<String, Double>> getStats(@PathVariable Long userId) {
        return ResponseEntity.ok(transactionService.getStats(userId));
    }
}
