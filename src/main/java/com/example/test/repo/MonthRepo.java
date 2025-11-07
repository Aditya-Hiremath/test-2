package com.example.test.repo;

import com.example.test.model.Month;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonthRepo extends JpaRepository<Month,Integer> {
}
