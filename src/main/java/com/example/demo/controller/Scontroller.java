package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Staff;
import com.example.demo.service.Stservice;

@RestController
@RequestMapping("/staffs")
public class Scontroller {
private final Stservice stservice;
public Scontroller(Stservice stservice){
    this.stservice=stservice;
}
@PostMapping
public Staff createStaff(@RequestBody Staff staff){
    return stservice.createStaff(staff);
}
@GetMapping
public List<Staff> getStaffs(){
    return stservice.getAllStaffs();
}
}
