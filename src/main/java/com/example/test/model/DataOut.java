package com.example.test.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DataOut {
    @Id
    private  int Month;
    private String Location;
    private String Code;
    private String Year;
    private String Value;
    private String Unit;
}
