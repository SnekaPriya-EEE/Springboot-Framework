package com.Springfirst.SpingBootBasics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;



@SpringBootApplication
@ComponentScan(basePackages= {"com.Springfirst.SpingBootBasics","controller"})
public class App {
    public static void main(String[] args) {
        System.out.println("spring boot application started!");
        SpringApplication.run(App.class, args);
    }
}
