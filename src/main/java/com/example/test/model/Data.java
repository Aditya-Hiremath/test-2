package com.example.test.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@lombok.Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Data {

    private String fYear;
    @Id
    private int srNo;
    private String catName;
    private String location;
    private String uom;
    private String Apr;
    private String May;
    private String June;
    private  String July;
    private String Aug;
    private String Sept;
    private String Oct;
    private String Nov;
    private String Dec;
    private String Jan;
    private String Feb;
    private String Mar;
    private String Total;
}
