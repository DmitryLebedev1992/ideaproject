package web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import web.entity.Employee;
import web.service.EmployeeService;
import web.service.EmployeeServiceImpl;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class RESTController {
    
    private EmployeeService employeeService;
    
    public RESTController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    @GetMapping(path = "/employees", produces = "application/json")
    public List<Employee> getAllEmployees(){
       return employeeService.getAllEmployees();
    }
    
}
