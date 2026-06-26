package com.example.demo.service;

import com.example.demo.Model.TeacherModel;
import com.example.demo.repository.TeacherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    @Autowired
    TeacherRepo teacherRepo;
    public List<TeacherModel> getAllTeacher(){
        return teacherRepo.findAll();
    }
    public TeacherModel getByTeacherId(int tid){
        return teacherRepo.findById(tid).orElse(null);
    }
    public TeacherModel addTeacher(TeacherModel teacherModel){
        return teacherRepo.save(teacherModel);
    }
    public TeacherModel updateTeacher(int tid, TeacherModel teacherModel) {

        if (teacherRepo.findById(tid).isPresent()) {

            TeacherModel teachermodel = teacherRepo.findById(tid).get();

            teachermodel.setName(teacherModel.getName());
            teachermodel.setDepartmentName(teacherModel.getDepartmentName());

            return teacherRepo.save(teachermodel);
        }

        return null;
    }
    public void deleteTeacher(int id){
        teacherRepo.deleteById(id);
    }
}
