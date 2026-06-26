package com.jaydip.hospitalManagement.Repository;

import com.jaydip.hospitalManagement.Model.PatientModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<PatientModel,Long> {

}
