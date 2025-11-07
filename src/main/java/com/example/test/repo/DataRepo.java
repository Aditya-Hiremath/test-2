package com.example.test.repo;

import com.example.test.model.Data;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataRepo extends JpaRepository<Data,Integer> {
}
