package com.love2code.aispringproject.utils;

import com.love2code.aispringproject.model.Employee;

import java.util.List;

public class EmployeePrompt {

    private String formatForLLM(List<Employee> employees) {
        StringBuilder sb = new StringBuilder();

        for (Employee e : employees) {
            sb.append(String.format(
                    "Name: %s, Dept: %s, Age: %d, Exp: %d years, Salary: %.2f%n",
                    e.getName(),
                    e.getDepartment(),
                    e.getAge(),
                    e.getExperience(),
                    e.getSalary()
            ));
        }
        return sb.toString();
    }

    public String buildPrompt(double minSalary, List<Employee> employees) {
        return """
        You are an HR analytics expert.

        Task:
        Analyze employees whose salary is greater than %s.

        Instructions:
        - Identify department trends
        - Spot salary vs experience anomalies
        - Provide 3 actionable insights

        Employee Data:
        %s
        """.formatted(minSalary, formatForLLM(employees));
    }

}
