package com.love2code.aispringproject.service;

import com.love2code.aispringproject.model.Employee;
import com.love2code.aispringproject.model.SalaryIntent;
import com.love2code.aispringproject.utils.EmployeePrompt;
import com.love2code.aispringproject.utils.EmployeeUtils;
import com.love2code.aispringproject.utils.SalaryIntentPrompt;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final ChatClient chatClient;

    public EmployeeService(ChatClient.Builder ollamaBuilder) {
        this.chatClient = ollamaBuilder.build();
    }
    private static List<Employee> lstOfEmployee = EmployeeUtils.getAllEmployees();

    private String getMaxSalaryEmployee(SalaryIntent salaryIntent) {
        Employee employee = lstOfEmployee.stream().max(Comparator.comparingDouble(Employee::getSalary)).orElse(null);
        System.out.println("max "+employee);
        String strUIPrompt = SalaryIntentPrompt.buildEmployeeUiResponsePrompt(
                salaryIntent, employee
        );
        return this.chatClient.prompt(strUIPrompt).call().content();
    }

    private String getMinSalaryEmployee(SalaryIntent salaryIntent) {
        Employee employee = lstOfEmployee.stream().min(Comparator.comparingDouble(Employee::getSalary)).orElse(null);
        System.out.println("min "+employee);
        String strUIPrompt = SalaryIntentPrompt.buildEmployeeUiResponsePrompt(
                salaryIntent, employee
        );
        return this.chatClient.prompt(strUIPrompt).call().content();
    }

    private String getAvgSalaryEmployee(SalaryIntent salaryIntent) {
        double dSalary = lstOfEmployee.stream().mapToDouble(Employee :: getSalary).average().orElse(00.00);
        System.out.println("average "+dSalary);
        String strUIPrompt = SalaryIntentPrompt.buildEmployeeUiResponsePrompt(
                salaryIntent, dSalary
        );
        return this.chatClient.prompt(strUIPrompt).call().content();
    }

    public List<Employee> getEmployeeWithSalaryAbove(double minSalary) {
        return lstOfEmployee.stream().filter(emp -> emp.getSalary() > minSalary).collect(Collectors.toList());
    }

    public Object handleEmployeeAskQues(String strQues) {

        String prompt = SalaryIntentPrompt.buildclassifyIntentPrompt(strQues);
        String rawStringEnum = this.chatClient.prompt(prompt).call().content();
        System.out.println("==== "+rawStringEnum+" ===");
        SalaryIntent salaryIntent = SalaryIntent.valueOf(
                rawStringEnum.trim().toUpperCase()
        );

        return switch (salaryIntent) {
            case MAX_SALARY -> getMaxSalaryEmployee(salaryIntent);
            case AVERAGE_SALARY -> getAvgSalaryEmployee(salaryIntent);
            case MIN_SALARY -> getMinSalaryEmployee(salaryIntent);
            case UNKNOWN -> "not found";
        };
    }
}
