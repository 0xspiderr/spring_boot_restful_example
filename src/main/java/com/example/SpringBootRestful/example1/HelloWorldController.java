package com.example.SpringBootRestful.example1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController
{
    private int a;
    @GetMapping("hello_world")
    public String hello_world()
    {
        return "Hello world!";
    }
}
