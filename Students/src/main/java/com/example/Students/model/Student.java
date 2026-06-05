package com.example.Students.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {

    @Id
    private int rno;
    @NotBlank(message = "name can't be empty")
    private String name;
    @NotNull
    private int age;
    @Email
    private String email;


//    public int getRno() {
//        return rno;
//    }
//
//    public void setRno(int rno) {
//        this.rno = rno;
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public void setAge(int age) {
//        this.age = age;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
}
