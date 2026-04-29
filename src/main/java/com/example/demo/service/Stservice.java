package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Staff;
import com.example.demo.repository.Srepository;

@Service
public class Stservice {
private final Srepository srepository;
public Stservice(Srepository srepository){
    this.srepository=srepository;
}
public Staff createStaff(Staff staff){
    return srepository.save(staff);
}
public List<Staff> getAllStaffs(){
    return srepository.findAll();
}
}
