package com.example.demo.controller;

import com.example.demo.entity.Teacher;
import com.example.demo.repo.TeacherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class TeacherController {

    @Autowired
    TeacherRepo teacherRepo;

    @PostMapping("api/teachers")
    public ResponseEntity<Teacher> saveTeacher(@RequestBody Teacher teacher){
        return new ResponseEntity<>(teacherRepo.save(teacher), HttpStatus.CREATED);
    }

    @GetMapping("api/teachers")
    public ResponseEntity<List<Teacher>> getTeachers(){
         return new ResponseEntity<>(teacherRepo.findAll(), HttpStatus.OK);
    }

    @GetMapping("api/teachers/{id}")
    public ResponseEntity<Teacher> getTeacher(@PathVariable long id){
        Optional<Teacher> teacher = teacherRepo.findById(id);
        if(teacher.isPresent()){
            return new ResponseEntity<>(teacher.get(), HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("api/teachers/{id}")
    public ResponseEntity<Teacher> updateTeacher(@PathVariable long id, @RequestBody Teacher teach){
        Optional<Teacher> teacher = teacherRepo.findById(id);
        if(teacher.isPresent()){
            teacher.get().setTeacherName(teach.getTeacherName());
            teacher.get().setTeacherEmail(teach.getTeacherEmail());
            teacher.get().setTeacherAddress(teach.getTeacherAddress());
            return new ResponseEntity<>(teacherRepo.save(teacher.get()), HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("api/teachers/{id}")
    public ResponseEntity<Teacher> deleteTeacher(@PathVariable long id){
        Optional<Teacher> teacher = teacherRepo.findById(id);
        if(teacher.isPresent()){
            teacherRepo.deleteById(id);
            return new ResponseEntity<>(HttpStatus.ACCEPTED);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
