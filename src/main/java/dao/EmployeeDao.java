package dao;

import enums.MutationResult;
import model.*;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Optional;

public class EmployeeDao {
    public MutationResult addEmployee(Connection connection, EmployeeAdd employee) {
        String checkDuplicateEmailQuery = "SELECT 1 FROM employees WHERE email = ?";
        try(PreparedStatement statement = connection.prepareStatement(checkDuplicateEmailQuery)){
            statement.setString(1, employee.getEmail());
            ResultSet exists = statement.executeQuery();
            if(exists.next()){
                return MutationResult.DUPLICATE;
            }
        }catch (SQLException e){
            System.err.println(e.getMessage());
            return MutationResult.FAILED;
        }
        String insertDataQuery = "INSERT INTO employees (name, email, department, salary, joining_date) VALUES (?, ?, ?, ?, ?);";
        try (PreparedStatement statement = connection.prepareStatement(insertDataQuery)) {
            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getDepartment());
            statement.setBigDecimal(4, BigDecimal.valueOf(employee.getSalary()));
            statement.setDate(5, Date.valueOf(employee.getJoiningDate()));
            int x = statement.executeUpdate();
            return x > 0 ? MutationResult.SUCCESS : MutationResult.FAILED;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return MutationResult.FAILED;
        }
    }

    public Optional<Employee> getEmployeeById(Connection connection, Long id){
        String getEmployeeQuery = "SELECT * FROM employees WHERE id = ? AND active = true";
        try(PreparedStatement statement = connection.prepareStatement(getEmployeeQuery)){
            statement.setLong(1, id);
            ResultSet rs = statement.executeQuery();

            if(rs.next()){
                Employee employee = new Employee(rs.getLong("id"),
                        rs.getString("name"), rs.getString("email"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getDate("joining_date").toLocalDate(),
                        rs.getBoolean("active"));
                return Optional.of(employee);
            }
            return Optional.empty();
        }catch (SQLException e){
            System.err.println(e.getMessage());
            return Optional.empty();
        }
    }

    public MutationResult softDeleteEmployee(Connection connection, Long id){
        String deleteEmployeeQuery = "UPDATE employees SET active = false WHERE id = ? AND active = true";
        try(PreparedStatement statement = connection.prepareStatement((deleteEmployeeQuery))){
            statement.setLong(1, id);
            int count = statement.executeUpdate();
            if(count == 0){
                return MutationResult.NOT_FOUND;
            }
            return MutationResult.SUCCESS;
        }catch (SQLException e){
            System.out.println(e.getMessage());
            return MutationResult.FAILED;
        }
    }
}
