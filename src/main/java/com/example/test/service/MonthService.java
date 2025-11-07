package com.example.test.service;

import com.example.test.model.Data;
import com.example.test.model.Month;
import com.example.test.repo.MonthRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MonthService {
@Autowired
private MonthRepo repo;

    public void addMonthData(Data data) {


        Month m3 = new Month();
        m3.setMonthNum(2);
        m3.setValue(data.getMar());

        Month m4 = new Month();
        m4.setMonthNum(3);
        m4.setValue(data.getApr());

        Month m5 = new Month();
        m5.setMonthNum(4);
        m5.setValue(data.getMay());

        Month m6 = new Month();
        m6.setMonthNum(5);
        m6.setValue(data.getJune());

        Month m7 = new Month();
        m7.setMonthNum(6);
        m7.setValue(data.getJuly());

        Month m8 = new Month();
        m8.setMonthNum(7);
        m8.setValue(data.getAug());

        Month m9 = new Month();
        m9.setMonthNum(8);
        m9.setValue(data.getSept());

        Month m10 = new Month();
        m10.setMonthNum(9);
        m10.setValue(data.getOct());

        Month m11 = new Month();
        m11.setMonthNum(10);
        m11.setValue(data.getNov());

        Month m12 = new Month();
        m12.setMonthNum(11);
        m12.setValue(data.getDec());

        Month m1 = new Month();
        m1.setMonthNum(0);
        m1.setValue(data.getJan());

        Month m2 = new Month();
        m2.setMonthNum(1);
        m2.setValue(data.getFeb());


        repo.save(m3);
        repo.save(m4);
        repo.save(m5);
        repo.save(m6);
        repo.save(m7);
        repo.save(m8);
        repo.save(m9);
        repo.save(m10);
        repo.save(m11);
        repo.save(m12);

        repo.save(m1);
        repo.save(m2);



    }
}
