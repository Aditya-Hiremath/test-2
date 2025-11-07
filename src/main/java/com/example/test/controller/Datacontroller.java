package com.example.test.controller;

import com.example.test.model.Data;
import com.example.test.model.DataOut;
import com.example.test.service.DataService;
import com.example.test.service.MonthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Datacontroller {
    @Autowired
    private DataService service;
    @Autowired
    private MonthService mService;

    @GetMapping("/data")
    public List<DataOut> getData(){
        return service.getData();
    }

    @PostMapping("/data")
    public void saveData(@RequestBody Data data){
        System.out.println(data);


        service.addData(data);


    }
}
