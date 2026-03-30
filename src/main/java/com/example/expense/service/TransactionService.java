package com.example.expense.service;

import com.example.expense.model.Transaction;
import com.example.expense.model.User;
import com.example.expense.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserService userService;

    public TransactionService(TransactionRepository transactionRepository, UserService userService) {
        this.transactionRepository = transactionRepository;
        this.userService = userService;
    }

    public List<Transaction> getTransactionsByUser(Long userId) {
        return transactionRepository.findByUserId(userId);
    }

    public Transaction addTransaction(Long userId, Transaction transaction) {
        User user = userService.getUserById(userId);
        transaction.setUser(user);
        if (transaction.getDate() == null) {
            transaction.setDate(new Date());
        }
        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Long transactionId) {
        transactionRepository.deleteById(transactionId);
    }

    public Map<String, Double> getStats(Long userId) {
        List<Transaction> transactions = transactionRepository.findByUserId(userId);
        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : transactions) {
            if ("Thu".equalsIgnoreCase(t.getType())) {
                totalIncome += t.getAmount();
            } else if ("Chi".equalsIgnoreCase(t.getType())) {
                totalExpense += t.getAmount();
            }
        }

        Map<String, Double> stats = new HashMap<>();
        stats.put("totalIncome", totalIncome);
        stats.put("totalExpense", totalExpense);
        stats.put("balance", totalIncome - totalExpense);

        return stats;
    }
}
