package ru.netology.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class ConfigController {

    @Value("${active.profiles}")
    private String fromConfiguration;

    @GetMapping
    public String get(){
        return fromConfiguration;
    }

}
