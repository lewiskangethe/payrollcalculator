package com.pluralsight;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Lewis");
        students.add("Nam");
        students.add("Martha");
        students.add("Ajith");

        System.out.println(students);

        for (String student: students){
            System.out.println(student);
        }
    }
}
