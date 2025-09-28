package com.taivoit.laptopshop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String index() {
        return "Hello world from spring boot";
    }

    @GetMapping("/user")
    public String user(){
        return "This is route for user access!";
    }

    @GetMapping("/admin")
    public String admin(){
        return "This is route for admin access!";
    }
}
