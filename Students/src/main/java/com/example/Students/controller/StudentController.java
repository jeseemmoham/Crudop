package com.example.Students.controller;

import com.example.Students.Dto.ClientDto;
import com.example.Students.Dto.StudentDto;
import com.example.Students.model.Student;
import com.example.Students.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class StudentController {
    @Autowired
    StudentService s;
//    @GetMapping("get")
//    public List<Student> getAll(){
//        return s.getStudent();
//    }
    @GetMapping("get/custom")
    public List<Student> getCustom(@Param("name") String name,
    @Param("age") int age){
       return s.getAllByNameandAge(name,age);
    }
    @GetMapping("gets/{age}")
    public List<Student> getByAge(@PathVariable("age") int age){
        return s.getStuByAge(age);
    }
    @GetMapping("got/{rno}")
    public StudentDto getByRno(@PathVariable int rno){
        return s.getByRoll(rno);
    }
    @PutMapping("/put")
    public String put(@RequestBody Student st){
        s.updateStudent(st);
        return "updated";
    }
    @PostMapping("get")
    public String addStudent(@Valid @RequestBody Student std){
        s.addstudet(std);
        return "added";
    }
    @PostMapping("post/filter")
    public List<Student> getByAge(@Param("name") String name,@Param("age") int age){
        return s.getByAgeAndName(name,age);
    }
    @PostMapping("pos")
        public StudentDto addStudents(@Valid @RequestBody StudentDto st){
             return s.addStud(st);
        }
    @DeleteMapping("at")
    public String deleteStudent(){
        s.del();
        return "deleted";
    }
    @DeleteMapping("get/{rno}")
    public String deleteStudent(@PathVariable int rno ){
        s.delete(rno);
        return "deleted";
    }
    @GetMapping("client")
    public List<ClientDto> getClients(){
        return s.getClient();
    }

    @GetMapping("students")
    public Page<Student> gwtAllStudents(@RequestParam("page") int page,
                                        @RequestParam("size") int size){
    return s.getAllStudents(page,size);
    }
}
