package com.craft;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private int id;
    private String name;
    private int age;
    private Address address;
    private List<Subject> subjects;

    public void getHello() {
        System.out.println("Hello Springers");
    }

    public void getDetails() {
        System.out.println("Student: " + this);
        if (subjects != null && !subjects.isEmpty()) {
            int index = 1;
            for (Subject subject : subjects) {
                System.out.println("Subject " + index + ": " + subject.getSubjectName());
                index++;
            }
        }
    }
}