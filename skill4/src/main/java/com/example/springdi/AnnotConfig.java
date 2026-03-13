package com.example.springdi;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AnnotConfig {

    @Bean
    public Student studentConstructorAnnotation() {
        return new Student(201, "Carol", "Information Technology", 1);
    }

    @Bean
    public Student studentSetterAnnotation() {
        Student s = new Student(202, "Dave", "", 0);
        s.setCourse("Electrical");
        s.setYear(4);
        return s;
    }
}
