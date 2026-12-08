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
    
    void deleteAllEmployees() throws SQLException; //Añadimos la nueva funcionalidad
}
