package com.example.demo.controller;

import com.example.demo.Model.TeacherModel;
import com.example.demo.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestController
public class TeacherController {

    @Autowired
    TeacherService teacherService;

    @GetMapping("/teachers")
    public ResponseEntity<List<TeacherModel>> getAllTeacher() {
        return new ResponseEntity<>(teacherService.getAllTeacher(), OK);
    }

    @GetMapping("/teachers/{tid}")
    public ResponseEntity<TeacherModel> getByTeacherId(@PathVariable int tid) {
        return new ResponseEntity<>(teacherService.getByTeacherId(tid), OK);
    }

    @PostMapping("/teachers")
    public ResponseEntity<?> addTeacher(@RequestBody TeacherModel teacherModel){
        try {
            TeacherModel teacherModel1 = teacherService.addTeacher(teacherModel);
            return new ResponseEntity<>(teacherModel1,OK);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),INTERNAL_SERVER_ERROR);
        }
    }
//    @PutMapping("/teachers/{tid}")
//    public ResponseEntity<String> updateTeacher(@PathVariable int tid,@RequestBody TeacherModel teacherModel){
//
//        TeacherModel teacherModel1=teacherService.getByTeacherId(tid);
//        try{
//            teacherModel1=teacherService.updateTeacher(tid,teacherModel);
//        } catch (Exception e) {
//            return new ResponseEntity<>(e.getMessage(),NOT_FOUND);
//        }
//        if (teacherModel1!=null){
//            return new ResponseEntity<>("Teacher Data Updated!",OK);
//        }
//        else {
//            return new ResponseEntity<>("Teacher Data Not Updated!",BAD_REQUEST);
//        }
//    }
        @PutMapping("/teachers/{tid}")
        public ResponseEntity<String> updateTeacher(
                @PathVariable int tid,
                @RequestBody TeacherModel teacherModel) {

            TeacherModel updatedTeacher = teacherService.updateTeacher(tid, teacherModel);

            if (updatedTeacher != null) {
                return ResponseEntity.ok("Teacher Data Updated!");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Teacher Not Found!");
            }
        }
    @DeleteMapping("/teachers/{id}")
    public ResponseEntity<String> deleteTeacher(@PathVariable int id){
        TeacherModel teacherModel=teacherService.getByTeacherId(id);
        if(teacherModel!=null){
            teacherService.deleteTeacher(id);
            return new ResponseEntity<>("Teachers Data is Deleted!",OK);
        }
        else{
            return new ResponseEntity<>("Teachers Data is  Not Deleted!",NOT_FOUND);
        }
    }
}
