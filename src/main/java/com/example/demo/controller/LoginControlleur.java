package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller 
public class LoginControlleur {

    @GetMapping("/")
    public String log(Model model){
        model.addAttribute("message", "Hello World !!");
        return "login";
    }


}