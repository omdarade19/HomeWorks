package com.example.Tutorials.dto;

import java.time.LocalDate;

public class EmployeeDTO {

    private Long id;

    private String name;

    private String email;

    private Integer age;

    private LocalDate localdate;

    private Boolean isActive;

    public EmployeeDTO(){

    }

    public EmployeeDTO(Long id, String name, String email, Integer age, LocalDate localdate, Boolean isActive){
        this.id = id;
        this.name = name;
        this.email =email;
        this.age = age;
        this.localdate =localdate;
        this.isActive = isActive;
    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id =id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public Integer getAge(){
        return age;
    }

    public LocalDate getLocaldate(){
        return localdate;
    }

    public Boolean getIsActive(){
        return isActive;
    }
}

