package com.example.demo.repository;


import com.example.demo.Model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@SuppressWarnings("NullableProblems")
@Repository
public interface Studentrepo extends JpaRepository<StudentModel,Integer> {

}
