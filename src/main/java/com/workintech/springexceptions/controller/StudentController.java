package com.workintech.springexceptions.controller;

import com.workintech.springexceptions.entity.Student;
import com.workintech.springexceptions.exceptions.StudentException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
public class StudentController {
    private Map<Long, Student> students;

    @PostConstruct
    public void init(){
        students = new HashMap<>();
        students.put(1L,new Student(1L,"Salih","Şengül",90,true));
    }

    @GetMapping("/")
    public List<Student> findAll(){
        return students.values().stream().toList();
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable long id){
        if(id<=0){
            throw new StudentException("id: "+id+" cannot be equals or smaller than 0", HttpStatus.BAD_REQUEST);
        }

        if(!students.containsKey(id)){
            throw new StudentException("id: "+id+" not found", HttpStatus.NOT_FOUND);
        }
        return students.get(id);
    }
}
