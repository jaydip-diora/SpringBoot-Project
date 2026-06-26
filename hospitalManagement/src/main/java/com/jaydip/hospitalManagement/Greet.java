package com.jaydip.hospitalManagement;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Greet {

    @RequestMapping("/")
    public String Hospital() {
        return "Wel-come to Hospital Management!";
    }
}
