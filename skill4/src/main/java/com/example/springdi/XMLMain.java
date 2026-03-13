package com.example.springdi;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XMLMain {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml")) {
            Student s1 = (Student) ctx.getBean("studentConstructorXML");
            Student s2 = (Student) ctx.getBean("studentSetterXML");

            System.out.println("XML - Constructor Injection: " + s1);
            System.out.println("XML - Setter Injection: " + s2);
        }
    }
}
