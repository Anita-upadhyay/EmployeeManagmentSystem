package com.example.Employee.Controller;

import com.example.Employee.Dto.EmployeeDto;
import com.example.Employee.Service.EmplpyeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin("*")
@RestController
@RequestMapping("/api")
public class EmployeeController {
    private EmplpyeeService emplpyeeService;

    public EmployeeController(EmplpyeeService emplpyeeService)
    {
        this.emplpyeeService = emplpyeeService;
    }
     // Build Post Employee Rest API
    @PostMapping("/employee")
    public ResponseEntity<EmployeeDto>  createEmployee(@RequestBody EmployeeDto employeeDto)
    {
        EmployeeDto saveEmployee = emplpyeeService.createEmployee(employeeDto);
         return new ResponseEntity<>(saveEmployee, HttpStatus.CREATED);
    }
    // Build GEt Employee Rest Api
    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployeeBYId(@PathVariable("id") Long employeeId)
    {
        EmployeeDto employeeDto = emplpyeeService.getEmployeeById(employeeId);
         return ResponseEntity.ok(employeeDto);
    }

    @GetMapping("all")
    public ResponseEntity<List<EmployeeDto>> getAllEmployee()
    {
        List<EmployeeDto> employeeDtos = emplpyeeService.getAllEmployee();
          return ResponseEntity.ok(employeeDtos);
    }

   @PutMapping("{id}" )
    public  ResponseEntity<EmployeeDto> updateEmployeeById(@PathVariable("id") Long employeeId,  @RequestBody EmployeeDto updatedemployeedto)
    {
        EmployeeDto employeeDto = emplpyeeService.updateEmployees(employeeId, updatedemployeedto);
         return ResponseEntity.ok(employeeDto);

    }
      @DeleteMapping("{id}")
    public ResponseEntity<?> deleteEmployees(@PathVariable("id") Long Id)
    {
          emplpyeeService.deleteEmployees(Id);
        return ResponseEntity.ok("deleted by id");
    }
}
