package com.example.demo.controller;

import com.example.demo.Model.StudentModel;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

import static org.springframework.http.HttpStatus.*;
@SuppressWarnings("No war")
@RestController
public class StudentController {

    @Autowired
    StudentService studService;

    @GetMapping("/students")
    public ResponseEntity<List<StudentModel>> getAllStudent(){

        return new ResponseEntity<>(studService.getAllStudent(), OK);

    }
    @GetMapping("/students/{sid}")
    public ResponseEntity<StudentModel> getById(@PathVariable int sid){
        StudentModel studModel=studService.getById(sid);
        if(studModel!=null) {
            return new ResponseEntity<>(studModel,OK);
        } else {
            return new ResponseEntity<>(studModel, BAD_REQUEST);
        }
    }

    @PostMapping("/students")
    public ResponseEntity<?> addStudent(@RequestBody StudentModel studModel){
        try {
            StudentModel studModel1 = studService.addStudent(studModel);
            return new ResponseEntity<>(studModel1, CREATED);
        }
        catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/students/{sid}")
    public ResponseEntity<String> updateStudents(@PathVariable int sid,@RequestBody StudentModel studModel){
        StudentModel studModel1=studService.getById(sid);
        try{
            studModel1=studService.updateStudent(sid,studModel);
        }catch (Exception e){
            return new ResponseEntity<>("Filed To Update !", BAD_REQUEST);
        }
        if(studModel1!=null)
            return new ResponseEntity<>("Update Data!", OK);
        else
            return new ResponseEntity<>("Filed To Update !", BAD_REQUEST);

    }
    @DeleteMapping("/students/{sid}")
    public ResponseEntity<String> deleteByStudent(@PathVariable int sid){
        StudentModel studModel1=studService.getById(sid);
        if (studModel1!=null){
            studService.deleteByStudent(sid);
            return new ResponseEntity<>("Delete Student!",OK);
        }
        else {
            return new ResponseEntity<>("Filed Delete Student!",NOT_FOUND);
        }
    }
    public ResponseEntity<String> deleteStudent(){

        StudentModel studModel1 = new StudentModel();
        if (studModel1!=null){
            studService.deleteStudent();
            return new ResponseEntity<>("All Delete Student!",OK);
        }
        else {
            return new ResponseEntity<>("Filed Delete Student!",NOT_FOUND);
        }
    }
}
