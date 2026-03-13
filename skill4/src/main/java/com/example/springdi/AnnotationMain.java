package com.example.springdi;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationMain {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AnnotConfig.class)) {
            Student s1 = (Student) ctx.getBean("studentConstructorAnnotation");
            Student s2 = (Student) ctx.getBean("studentSetterAnnotation");

            System.out.println("Annotation - Constructor Injection: " + s1);
            System.out.println("Annotation - Setter Injection: " + s2);
        }
    }
}
