package com.example.demo.service;

import com.example.demo.Model.StudentModel;
import com.example.demo.repository.Studentrepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    Studentrepo studentrepo;

    public List<StudentModel> getAllStudent(){
        return studentrepo.findAll();
    }

    public StudentModel getById(int sid){
        return studentrepo.findById(sid).orElse(null);
    }
    public StudentModel addStudent(StudentModel studModel){
        return studentrepo.save(studModel);
    }
    public StudentModel updateStudent(int sid, StudentModel studModel) {
        if (studentrepo.findById(sid).isPresent()) {
            StudentModel existing = studentrepo.findById(sid).get();
            existing.setName(studModel.getName());
            existing.setCourse(studModel.getCourse());
            return studentrepo.save(existing);
        } else {
            return studentrepo.save(studModel);
        }
    }
    public void deleteByStudent(int id){
        studentrepo.deleteById(id);
    }
    public void deleteStudent(){
        studentrepo.deleteAll();
    }
}
