package com.zorvyn.finance.repository;

import com.zorvyn.finance.entity.Record;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RecordRepository extends JpaRepository<Record, Long> {

    List<Record> findByCategory(String category);
    List<Record> findByType(String type);
}