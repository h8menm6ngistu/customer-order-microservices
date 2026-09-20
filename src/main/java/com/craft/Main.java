package com.craft;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();

        try {
            int id = dao.createStudent("John Snow", "Java");
            System.out.println("Fetched by ID: " + dao.getStudentById(id));
            System.out.println("All students: " + dao.getAllStudents());
            System.out.println("Student count: " + dao.countStudents());
            System.out.println("Names: " + dao.getAllStudentNames());
            System.out.println("Is managed? " + dao.isStudentManaged(id));
        } finally {
            dao.close();
        }
    }
}