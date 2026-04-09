package com.example.Employee.Service;

import com.example.Employee.Dto.EmployeeDto;

import java.util.List;

public interface EmplpyeeService {
    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto getEmployeeById(Long employeeId);
    List<EmployeeDto> getAllEmployee();
    EmployeeDto updateEmployees(Long employeeId,EmployeeDto updateEmployee);
     void  deleteEmployees(Long EmployeeId);

}
