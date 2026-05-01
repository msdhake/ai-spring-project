package com.love2code.aispringproject.utils;

import com.love2code.aispringproject.model.Employee;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EmployeeUtils {

    private static final String[] DEPARTMENTS = {
            "sales", "hr", "developer", "it", "marketing", "tester"
    };

    private static final String[] NAMES = {
            "Amit", "Ravi", "Suresh", "Anita", "Neha", "Pooja",
            "Rahul", "Kiran", "Vikas", "Sunita", "Manoj", "Deepak"
    };

    private static final Random random = new Random();

    private static String randomName() {
        return NAMES[random.nextInt(NAMES.length)];
    }

    private static  int randomInt(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    private static String randomDepartment() {
        return DEPARTMENTS[random.nextInt(DEPARTMENTS.length)];
    }

    private static double randomSalary() {
        return 20000 + (100000 - 20000) * random.nextDouble();
    }
    public static List<Employee> getAllEmployees() {
        return IntStream.range(0, 50)
                .mapToObj(index -> new Employee(
                        UUID.randomUUID().toString(),
                        randomName(),
                        randomInt(25,80),
                        randomInt(0,25),
                        randomDepartment(),
                        randomSalary()
                )).collect(Collectors.toList());
    }
}
