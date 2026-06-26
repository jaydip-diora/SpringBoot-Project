package com.example.employee;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {


    public static void main(String[] args){
        System.out.println("Hello World");
    }
    @RequestMapping("/")
    public String gree(){
        return  "Hello Java";
    }

}
