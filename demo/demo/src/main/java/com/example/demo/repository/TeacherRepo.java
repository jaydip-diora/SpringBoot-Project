package com.example.demo.repository;

import com.example.demo.Model.TeacherModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepo extends JpaRepository<TeacherModel,Integer> {
}
