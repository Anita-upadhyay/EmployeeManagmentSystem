package com.example.Employee.Service;

import com.example.Employee.Dto.EmployeeDto;
import com.example.Employee.Entity.Employee;
import com.example.Employee.Mapper.EmployeeMapper;
import com.example.Employee.Repository.RepoEmp;
import com.example.Employee.exception.ResourceNotFound;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmplpyeeService {
    private final RepoEmp remp;
     public EmployeeServiceImpl (RepoEmp remp)
     {
         this.remp = remp;
     }

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
         Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
           Employee saveEmployee=remp.save(employee);


         return EmployeeMapper.mapToEMployeeDto(saveEmployee);
    }
    public EmployeeDto getEmployeeById(Long employeeId)
    {
      Employee
              employee=  remp.findById(employeeId).orElseThrow(() -> new ResourceNotFound("exceptio is not exist with given id "+employeeId));
       return EmployeeMapper.mapToEMployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {
         List<Employee> employees = remp.findAll();
        return  employees.stream().map(employee -> EmployeeMapper.mapToEMployeeDto(employee)).collect(Collectors.toList());

    }

    @Override
    public EmployeeDto updateEmployees(Long employeeId, EmployeeDto updateEmployee) {
            Employee employee=remp.findById(employeeId).orElseThrow(()-> new ResourceNotFound("the id is not exist" +employeeId));
              employee.setFirstName(updateEmployee.getFirstName());
              employee.setLastName(updateEmployee.getLastName());
              employee.setEmail(updateEmployee.getEmail());
           Employee updateEmpl = remp.save(employee);
               return EmployeeMapper.mapToEMployeeDto(updateEmpl);


    }
    public void deleteEmployees(Long EmployeeId){
         Employee employee = remp.findById(EmployeeId).orElseThrow(()-> new ResourceNotFound("id not exist"));
         remp.deleteById(EmployeeId);

    }
}
