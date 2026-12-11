package com.training.employeemanagement.dto;


public record EmployeeResponse(
    String id,
    String firstName,
    String lastName,
    String email,
    String mobileNumber,
    String department,
    String designation,
    Double salary
)
{
}