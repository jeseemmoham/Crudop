package com.example.Students.repository;

import com.example.Students.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {

    List<Student> findByNameAndAge(String name,int age);
    List<Student> findByAge(int age);
    @Query(nativeQuery = true,
      value="select * from Student where name=:name and age=:age")
    List<Student> findByAgeAndName(@Param("name") String name,@Param("age") int age);
}
