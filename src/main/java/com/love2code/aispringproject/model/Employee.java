package com.love2code.aispringproject.model;

import lombok.*;

@Data
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Employee {

    private String id;
    private String name;
    private int age;
    private int experience;
    private String department;
    private double salary;
}
