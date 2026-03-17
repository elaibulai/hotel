package com.webdev.newtech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class WebDevApplication {

    public static void main(String[] args) {

        SpringApplication.run(WebDevApplication.class, args);
    }

}
