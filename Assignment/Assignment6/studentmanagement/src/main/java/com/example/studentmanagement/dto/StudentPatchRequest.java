
package com.example.studentmanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class StudentPatchRequest {

    @Size(min = 2, max = 50,
          message = "Name must be between 2 and 50 characters")
    private String name;

    @Email(message = "Enter a valid email address")
    @Size(min = 1, message = "Email cannot be empty")
    private String email;

    @Size(min = 1, message = "Department cannot be empty")
    private String department;

    @Min(value = 16, message = "Age must be at least 16")
    private Integer age;

    public StudentPatchRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
