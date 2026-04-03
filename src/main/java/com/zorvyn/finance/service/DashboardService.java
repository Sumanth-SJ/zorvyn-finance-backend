package com.zorvyn.finance.service;

import com.zorvyn.finance.repository.RecordRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final RecordRepository repo;

    public DashboardService(RecordRepository repo) {
        this.repo = repo;
    }

    public double totalIncome() {
        return repo.findAll().stream()
                .filter(r -> "INCOME".equals(r.getType()))
                .mapToDouble(r -> r.getAmount())
                .sum();
    }

    public double totalExpense() {
        return repo.findAll().stream()
                .filter(r -> "EXPENSE".equals(r.getType()))
                .mapToDouble(r -> r.getAmount())
                .sum();
    }

    public double netBalance() {
        return totalIncome() - totalExpense();
    }
}