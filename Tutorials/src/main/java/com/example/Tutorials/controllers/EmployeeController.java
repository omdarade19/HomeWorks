package com.example.Tutorials.controllers;


import com.example.Tutorials.dto.EmployeeDTO;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @GetMapping("/get")
    public String getMySecretMessage(){
        System.out.println("Port running");
        return "My secret message";
    }

    @GetMapping("/{employeeId}")
    public EmployeeDTO employeeDetails(@PathVariable Long employeeId){
        return new EmployeeDTO(employeeId, "Om", "om@gmail.com",22, LocalDate.of(2025,04,19),true);
    }

    @GetMapping
    public String getAge(@RequestParam (required = false) Integer age,
                         @RequestParam (required = false) String sortBy){

        return "hi Age :"+age + sortBy;
    }

    @PostMapping
    public EmployeeDTO newEmployee(@RequestBody EmployeeDTO inpute){
       inpute.setId(23L);
       return inpute;
    }

    @PutMapping
    public String updateemployee(){
        return "hi from put;"
    }
}
