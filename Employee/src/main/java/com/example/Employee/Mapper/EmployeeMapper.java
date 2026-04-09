package com.example.Employee.Mapper;

import com.example.Employee.Dto.EmployeeDto;
import com.example.Employee.Entity.Employee;

public class EmployeeMapper {

    public static EmployeeDto mapToEMployeeDto(Employee employee)
    {
        return  new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }
    public static Employee mapToEmployee(EmployeeDto employeeDto)
    {
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );

    }


}
