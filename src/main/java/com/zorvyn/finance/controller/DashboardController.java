package com.zorvyn.finance.controller;

import com.zorvyn.finance.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/income")
    public double income() {
        return service.totalIncome();
    }

    @GetMapping("/expense")
    public double expense() {
        return service.totalExpense();
    }

    @GetMapping("/balance")
    public double balance() {
        return service.netBalance();
    }
}