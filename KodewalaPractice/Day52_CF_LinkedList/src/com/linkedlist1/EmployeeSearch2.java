package com.linkedlist1;

import java.util.LinkedList;

public class EmployeeSearch2 {

    public static void main(String[] args) {

        LinkedList<String> employees = new LinkedList<>();

        employees.add("Rahul");
        employees.add("Sonu");
        employees.add("Akshat");
        employees.add("Aman");
        employees.add("Vikas");

        String searchEmployee = "Akshat";
        boolean found = false;

        for (String employee : employees) {

            if (employee.equals(searchEmployee)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Employee Found");
        } else {
            System.out.println("Employee Not Found");
        }
    }
}