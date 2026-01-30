package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AboutController {

    @GetMapping("/getAppInfo")
    public  Map<String,String> getAppInfo(){
        Map<String,String> infoMap= new HashMap<>();
        infoMap.put("Name","Java  demo project");
        infoMap.put("Java", "Java 8");
        return infoMap;
    }
}
