package dao;

import model.Employee;
import java.sql.SQLException;
import java.util.List;

public interface Dao
{
    void addEmployee(Employee employee) throws SQLException;

    boolean updateEmployee(Employee employee) throws SQLException;

    boolean deleteEmployee(int id) throws SQLException;

    List<Employee> listEmployees() throws SQLException;
    
    List<Employee> listEmployeesBySalary(double minSalary) throws SQLException; //Añadimos la nueva funcionalidad
    
    List<Employee> listEmployeesByDepartment(String department) throws SQLException; //Añadimos una funcion nueva
    
    List<Employee> searchEmployeesByName(String name) throws SQLException; //Añadimos la nueva funcionalidad
    
    Employee findEmployeeById(int id) throws SQLException; //Añadimos la nueva funcionalidad

    void deleteAllEmployees() throws SQLException; //Añadimos la nueva funcionalidad
    
    int countEmployees() throws SQLException; //Añadimos la nueva funcionalidad
}
