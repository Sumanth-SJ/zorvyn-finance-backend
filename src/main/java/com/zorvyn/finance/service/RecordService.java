package com.zorvyn.finance.service;

import com.zorvyn.finance.entity.Record;
import com.zorvyn.finance.repository.RecordRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RecordService {

    private final RecordRepository repo;

    public RecordService(RecordRepository repo) {
        this.repo = repo;
    }

    public Record create(Record r) {
        if (r.getAmount() <= 0) {
            throw new RuntimeException("Amount must be positive");
        }
        return repo.save(r);
    }

    public List<Record> getAll() {
        return repo.findAll();
    }

    public List<Record> filterByCategory(String category) {
        return repo.findByCategory(category);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}