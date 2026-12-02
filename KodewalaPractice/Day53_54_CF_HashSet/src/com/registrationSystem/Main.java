package com.registrationSystem;

public class Main {

    public static void main(String[] args) {

        StudentRepository repository =
                new StudentRepository();

        StudentService service =
                new StudentService(repository);

        service.register(101);
        service.register(102);
        service.register(103);
        service.register(101);
        service.register(104);
        service.register(102);

        service.displayStudents();
    }
}
