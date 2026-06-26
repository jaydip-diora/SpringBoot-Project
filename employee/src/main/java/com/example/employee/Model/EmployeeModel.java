package com.example.employee.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;
import org.hibernate.engine.jdbc.Size;

import javax.validation.constraints.NotBlank;

@Entity
@Table(name = "Employee")
@Setter
@Getter
public class EmployeeModel {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", length = 40,nullable = false)
    @NotBlank(message = "Name is Fill It!")
    private String name;

    @Column(name = "departName", length = 40,nullable = false)
    private String departName;

    @Column(name = "salary", length = 40,nullable = false)
    private int salary;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartName() {
        return departName;
    }

    public void setDepartName(String departName) {
        this.departName = departName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
