package com.craft;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ConfigurableApplicationContext context =
                new ClassPathXmlApplicationContext("beansConfig.xml");

        try {
            Student student = context.getBean("student", Student.class);
            student.getHello();
            student.getDetails();

            // Singleton check: same instance returned
            Student s1 = context.getBean("prototypeStudent", Student.class);
            Student s2 = context.getBean("prototypeStudent", Student.class);
            System.out.println("Prototype same instance? " + (s1 == s2));
            s1.setName("Updated Prototype");
            System.out.println("s1 name: " + s1.getName() + " | s2 name: " + s2.getName());
        } finally {
            context.close();
        }
    }
}