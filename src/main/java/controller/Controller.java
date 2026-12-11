package controller;

import dao.Dao;
import model.Employee;
import java.sql.SQLException;
import java.util.List;

public class Controller
{
    private final Dao dao;

    public Controller(Dao dao)
    {
        this.dao = dao;
    }

    public void addEmployee(Employee employee) throws SQLException
    {
        dao.addEmployee(employee);
    }

    public boolean updateEmployee(Employee employee) throws SQLException
    {
        return dao.updateEmployee(employee);
    }
    
    public int countEmployees() throws SQLException
    {
        return dao.countEmployees();
    }

    public boolean deleteEmployee(int id) throws SQLException
    {
        return dao.deleteEmployee(id);
    }

    public List<Employee> listEmployees() throws SQLException
    {
        return dao.listEmployees();
    }
    
    public List<Employee> listEmployeesBySalary(double minSalary) throws SQLException
    {
        return dao.listEmployeesBySalary(minSalary);
    }
    
    public List<Employee> listEmployeesByDepartment(String department) throws SQLException
    {
       return dao.listEmployeesByDepartment(department);
    }
    
    public List<Employee> searchEmployeesByName(String name) throws SQLException
    {
        return dao.searchEmployeesByName(name);
    }
    
    public Employee findEmployeeById(int id) throws SQLException
    {
        return dao.findEmployeeById(id);
    }   
    
    public void deleteAllEmployees() throws SQLException //Añadimos la nueva funcionalidad
    {
        dao.deleteAllEmployees();
    }
    
    

    public void exit()
    {
        System.exit(0);
    }
}