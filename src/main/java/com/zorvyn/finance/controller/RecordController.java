package com.zorvyn.finance.controller;

import com.zorvyn.finance.entity.Record;
import com.zorvyn.finance.service.RecordService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/records")
public class RecordController {

    private final RecordService service;

    public RecordController(RecordService service) {
        this.service = service;
    }

    @PostMapping
    public Record create(@RequestBody Record r) {
        return service.create(r);
    }

    @GetMapping
    public List<Record> getAll() {
        return service.getAll();
    }

    @GetMapping("/category")
    public List<Record> filter(@RequestParam String category) {
        return service.filterByCategory(category);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}