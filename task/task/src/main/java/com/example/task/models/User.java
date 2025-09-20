package com.example.task.models;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection="emp")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    private String employeeId;
    private String EmployeeName;
    private String EmployeeEmail;
    private String EmployeeLocation;
}