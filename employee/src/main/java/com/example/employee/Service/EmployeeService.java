package com.example.employee.Service;

import com.example.employee.Model.EmployeeModel;
import com.example.employee.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public List<EmployeeModel> getALlEmployee() {
        return employeeRepository.findAll();
    }

    public EmployeeModel getByIdEmployee(int id) {
        return employeeRepository.findById(id).
                orElseThrow(() -> new RuntimeException("Employee with ID " + id + " not found"));
    }

    public EmployeeModel addEmployee(EmployeeModel employeeModel) {
        return employeeRepository.save(employeeModel);
    }

    public EmployeeModel updateEmployee(int id, EmployeeModel employeeModel) {

        EmployeeModel employeeModel1 = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee with ID " + id + " not found"));

        employeeModel1.setName(employeeModel.getName());
        employeeModel1.setDepartName(employeeModel.getDepartName());
        employeeModel1.setSalary(employeeModel.getSalary());

        return employeeRepository.save(employeeModel1);
    }
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}
