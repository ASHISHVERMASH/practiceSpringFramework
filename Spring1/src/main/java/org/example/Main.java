package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Student Student1 = (Student) context.getBean("Student1");
        Student Student2 = (Student) context.getBean("Student2");


        System.out.println(Student1);
        System.out.println(Student2);
    }
}