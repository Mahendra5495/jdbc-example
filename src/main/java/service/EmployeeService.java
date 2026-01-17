package service;

import dao.EmployeeDao;
import enums.MutationResult;
import model.Employee;
import model.EmployeeAdd;

import java.sql.*;
import java.util.Optional;

public class EmployeeService {
    private final EmployeeDao employeeDao;
    private final Connection connection;

    public EmployeeService(EmployeeDao employeeDao, Connection connection) {
        this.employeeDao = employeeDao;
        this.connection = connection;
    }

    public void addEmployee(EmployeeAdd employee) {
        MutationResult inserted = employeeDao.addEmployee(connection, employee);

        if (inserted.equals(MutationResult.SUCCESS)) {
            System.out.println("Employee added successfully");
        } else if (inserted.equals(MutationResult.DUPLICATE)) {
            System.out.println("Duplicate email found");
        }
    }

    public void getEmployee(Long id){
        Optional<Employee> employee = employeeDao.getEmployeeById(connection, id);
        if (employee.isPresent()) {
            System.out.println(employee);
        }else{
            System.out.println("Employee not found");
        }
    }

    public void deleteEmployee(Long id){
        MutationResult deleted = employeeDao.softDeleteEmployee(connection, id);
        if(deleted.equals(MutationResult.SUCCESS)){
            System.out.println("Employee deleted successfully");
        }else if(deleted.equals(MutationResult.FAILED)) {
            System.out.println("Failed to delete employee");
        }else{
            System.out.println("Employee not found");
        }
    }

    public void updateEmployeeSalary(Long id, Double salary) {
        MutationResult salaryUpdated = employeeDao.updateSalary(connection, id, salary);
        if(salaryUpdated.equals(MutationResult.SUCCESS)){
            System.out.println("Salary updated successfully");
        } else if (salaryUpdated.equals(MutationResult.NOT_FOUND)) {
            System.out.println("Employee not found");
        }else{
            System.out.println("Error");
        }
    }
}
