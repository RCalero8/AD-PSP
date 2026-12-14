package com.salesianos.dam.ejemplo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EndPoints {
    @GetMapping("/public ")
    public String publicEndpoint(){
        return "Hola mundo";
    }

    @GetMapping("/user")
    public String usuario(){
        return "Hola usuario";
    }

    @GetMapping("/admin")
    public String admin(){
        return "Hola admin";
    }
}