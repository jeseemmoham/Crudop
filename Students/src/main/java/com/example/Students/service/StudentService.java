package com.example.Students.service;

import com.example.Students.Dto.ClientDto;
import com.example.Students.Dto.StudentDto;
import com.example.Students.model.Student;
import com.example.Students.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepository sr;
    public StudentService(StudentRepository sr) {
        this.sr = sr;
    }
//    public List<Student> getStudent(){
//        return sr.findAll();
//    }
    public Student getStu(int rno){
        return sr.findById(rno).orElse(new Student());
    }
    public void updateStudent(Student std){
        sr.save(std);
    }

    public void addstudet(Student std) {
        sr.save(std);
    }
    public void delete(int rno){
        sr.deleteById(rno);
    }

    public void del() {
        sr.deleteAll();
    }

    public List<Student> getAllByNameandAge(String name,int age) {
        return sr.findByNameAndAge(name,age);
    }

    public List<Student> getStuByAge(int age) {
     return sr.findByAge(age);
}

    public List<Student> getByAgeAndName(String name, int age) {
                return sr.findByAgeAndName(name, age);
    }

    public StudentDto getByRoll(int rno) {
      Student s1 =sr.findById(rno).orElseThrow();
      return convertToDto(s1);
    }
    public StudentDto convertToDto(Student s1){
        StudentDto std = new StudentDto();
        std.setRno(s1.getRno());
        std.setName(s1.getName());
        std.setAge(s1.getAge());
        return std;
    }

    public StudentDto addStud(StudentDto st) {
       Student student= sr.save(convertToStu(st));
       return convertToDto(student);
    }
    public Student convertToStu(StudentDto st1) {
        Student s2=new Student();
        s2.setRno(st1.getRno());
        s2.setName(st1.getName());
        s2.setAge(st1.getAge());
        return s2;
    }

    public List<ClientDto> getClient() {
        List<Student> students = sr.findAll();

        return students.stream()
                .map(this::convertToCl)
                .toList();
    }
    public ClientDto convertToCl(Student s1) {
        ClientDto client=new ClientDto();
        client.setRno(s1.getRno());
        client.setName(s1.getName());
        return client;
    }

    public Page<Student> getAllStudents(int page, int size) {
        return sr.findAll(PageRequest.of(page,size));
    }
}