package com.jaydip.hospitalManagement.Model;

import com.jaydip.hospitalManagement.Model.type.BloodGroupType;
import com.jaydip.hospitalManagement.Model.type.Gender;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table( name = "patient_tbl" ,
    uniqueConstraints = {
            @UniqueConstraint(name="Unique_patient_email",columnNames = "email"),
            @UniqueConstraint(name="Unique_patient_name_birthdate",columnNames = {"name","birthdate"}), // Unique constraints show Unique ness like two different data record name is same but same name or same birthdate of Both data is not valid.
            //so that time apply Unique constraints.

    },
    //indexes is use fast Query Support
    indexes = {
            @Index(name = "Idx_patient_birth_date",columnList = "birthdate")
    }
)
@Setter
@Getter
public class PatientModel {


    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private long id;


    @Column(nullable = false,length = 40)
    private String name;


    @ToString.Exclude
    private LocalDate birthdate;


    @Column(name = "email",nullable = false) //unique = true
    private String email;

//    @Column(columnDefinition = "ENUM('male','female','Transgender')")
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @CreationTimestamp  // Fill Current time value.
    @Column(updatable = false) //second time is not Update.
    private LocalDateTime createdAt;


    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;
}
