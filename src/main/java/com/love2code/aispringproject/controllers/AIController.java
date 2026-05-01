package com.love2code.aispringproject.controllers;

import com.love2code.aispringproject.model.Employee;
import com.love2code.aispringproject.service.AIService;
import com.love2code.aispringproject.service.EmployeeService;
import com.love2code.aispringproject.utils.EmployeePrompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ai/service")
public class AIController {


    @Autowired
    private AIService aiService;

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/check")
    public String getAIResponse(@RequestParam String message) {
        return aiService.askQuestion(message);
    }

    @GetMapping("/salary-analysis")
    public String getEmployeeAboveSalary(@RequestParam double minSalary) {
        EmployeePrompt employeePrompt = new EmployeePrompt();
        List<Employee> lstOfFilteredEmployees = employeeService.getEmployeeWithSalaryAbove(minSalary);
        String prompt = employeePrompt.buildPrompt(minSalary, lstOfFilteredEmployees);
        return aiService.askQuestion(prompt);
    }

    @PostMapping("/salary/ask")
    public Object ask(@RequestParam String strQues) {
        return employeeService.handleEmployeeAskQues(strQues);
    }
}
