package com.example.employee.Controller;
import com.example.employee.Model.EmployeeModel;
import com.example.employee.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
@RequiredArgsConstructor
@RestController

public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/employee")
    public ResponseEntity<List<EmployeeModel>> getALlEmployee(){
        return new ResponseEntity<>(employeeService.getALlEmployee(), HttpStatus.OK);
    }
    @GetMapping("/employee/{id}")
    public ResponseEntity<EmployeeModel> getByIdEmployee(@PathVariable int id){
        return new ResponseEntity<>(employeeService.getByIdEmployee(id),HttpStatus.OK);
    }
    @PostMapping("/employee")
    public ResponseEntity<?> addEmployee(@RequestBody @Valid EmployeeModel employeeModel){
        try{
            EmployeeModel employeeModel1=employeeService.addEmployee(employeeModel);
            return new ResponseEntity<>(employeeModel1,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/employee/{id}")
    public ResponseEntity<String> updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeModel employeeModel) {

        try {
            employeeService.updateEmployee(id, employeeModel);
            return ResponseEntity.ok("Employee Updated Successfully");
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    @DeleteMapping("/employee/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id){
            EmployeeModel employeeModel=employeeService.getByIdEmployee(id);
            if(employeeModel !=null){
                employeeService.deleteEmployee(id);
                return new ResponseEntity<>("Deleted!",HttpStatus.OK);

            }else {
                return new ResponseEntity<>("Not Deleted!",HttpStatus.BAD_REQUEST);
            }
    }
}
