package com.example.test.service;

import com.example.test.model.Data;
import com.example.test.model.DataOut;
import com.example.test.model.Month;
import com.example.test.repo.DataOutRepo;
import com.example.test.repo.DataRepo;
import com.example.test.repo.MonthRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class DataService {

    @Autowired
    private DataRepo repo;
    @Autowired
    private DataOutRepo outRepo;
    @Autowired
    private MonthRepo monthRepo;
    @Autowired MonthService monthService;






    public List<DataOut> getData() {
        return outRepo.findAll();

    }

    public void addData(Data data) {
        repo.save(data);

        monthService.addMonthData(data);

       for(int i = 3;i<=11;i++){
          Month m = monthRepo.findById(i).orElse(null);

           DataOut out = new DataOut();
           out.setMonth(i);
           out.setCode(data.getCatName());
           out.setYear(data.getFYear());
           out.setLocation(data.getLocation());
           out.setUnit(data.getUom());
           out.setValue(m.getValue());

           outRepo.save(out);

       }
       for(int i =1;i<3;i++){

           Month m = monthRepo.findById(i).orElse(null);
           DataOut out = new DataOut();
           out.setMonth(i);
           out.setCode(data.getCatName());
           out.setYear(data.getFYear());
           out.setLocation(data.getLocation());
           out.setUnit(data.getUom());
           out.setValue(m.getValue());

           outRepo.save(out);
       }



    }
}
