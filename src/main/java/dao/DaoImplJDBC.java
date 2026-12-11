package dao;

import model.Employee;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DaoImplJDBC implements Dao
{
    private static final String CONNECTION_DATA = "jdbc:mysql://localhost:3306/";
    private static final String DATABASE = "MP0485_employee";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private boolean initialized;

    private Connection connect() throws SQLException
    {
        if (!initialized)
        {
            try (Connection server = DriverManager.getConnection(CONNECTION_DATA, USER, PASSWORD);
                    Statement stmt = server.createStatement())
            {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DATABASE);
            }
            try (Connection database = DriverManager.getConnection(CONNECTION_DATA + DATABASE, USER, PASSWORD);
                    Statement stmt = database.createStatement())
            {
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS employees ("
                        + "id INT PRIMARY KEY AUTO_INCREMENT, "
                        + "name VARCHAR(50), "
                        + "age INT, "
                        + "email VARCHAR(50), "
                        + "phone INT, "
                        + "department VARCHAR(50), "
                        + "salary DOUBLE)");
            }
            initialized = true;
        }
        return DriverManager.getConnection(CONNECTION_DATA + DATABASE, USER, PASSWORD);
    }

    @Override
    public void addEmployee(Employee employee) throws SQLException
    {
        String query = "INSERT INTO employees (name, age, email, phone, department, salary) VALUES (?, ?, ?, ?, ?, ?)";//Añado el nuevo atributo y le pongo un ? mas
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query))
        {
            assignData(ps, employee);
            ps.executeUpdate();
        }
    }

    @Override
    public boolean updateEmployee(Employee employee) throws SQLException
    {
        String query = "UPDATE employees SET name=?, age=?, email=?, phone=? department=?, salary=? WHERE id=?";//añado el atributo
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query))
        {
            assignData(ps, employee);
            ps.setInt(7, employee.getId());//cambiamos el 5 por 6 ya que se añadió un nuevo atributo
            return ps.executeUpdate() > 0;
        }
    }
    
    @Override
    public int countEmployees() throws SQLException
    {
        try (Connection con = connect();
            PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM employees");
            ResultSet rs = ps.executeQuery())
        {
            rs.next();
            return rs.getInt(1);
        }
    }

    @Override
    public boolean deleteEmployee(int id) throws SQLException
    {
        String query = "DELETE FROM employees WHERE id=?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Employee> listEmployees() throws SQLException
    {
        List<Employee> employees = new ArrayList<>();
        try (Connection con = connect();
                PreparedStatement ps = con.prepareStatement("SELECT id, name, age, email, phone, department, salary FROM employees");//añado el nombre del atributo
                ResultSet rs = ps.executeQuery())
        {
            while (rs.next())
            {
                employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"),rs.getString("phone"), rs.getString("department"), rs.getDouble("salary")));//añado el nuevo atributo con su tipo de dato
            }
        }
        return employees;
    }
    
    
    @Override
    public List<Employee> listEmployeesBySalary(double minSalary) throws SQLException
    {
        List<Employee> employees = new ArrayList<>();
        
        String query = "SELECT id, name, age, email, phone, department, salary FROM employees WHERE salary > ?";
        
        try (Connection con = connect(); 
                PreparedStatement ps = con.prepareStatement(query))//añado el nombre del atributo
        {        
            ps.setDouble(1, minSalary);
            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"), rs.getString("phone"), rs.getString("department"), rs.getDouble("salary")));//añado el nuevo atributo con su tipo de dato
                }
            }
        }
        return employees;
    }
    
    @Override
    public List<Employee> listEmployeesByDepartment(String department) throws SQLException
    {
        List<Employee> employees = new ArrayList<>();
        
        String query = "SELECT id, name, age, email, phone, department, salary FROM employees WHERE department = ?";
        
        try (Connection con = connect(); 
                PreparedStatement ps = con.prepareStatement(query))//añado el nombre del atributo
        {        
            ps.setString(1, department);
            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"), rs.getString("phone"), rs.getString("department"), rs.getDouble("salary")));//añado el nuevo atributo con su tipo de dato
                }
            }
        }
        return employees;
    }
    
    @Override
    public List<Employee> searchEmployeesByName(String name) throws SQLException
    {
        List<Employee> employees = new ArrayList<>();
        String query = "SELECT id, name, age, email, phone, department, salary FROM employees WHERE name LIKE ?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next())
            {
                employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"), rs.getString("phone"), rs.getString("department"), rs.getDouble("salary")));
            }
        }
        return employees;
    }
    
    @Override //logica para la base de datos
    public void deleteAllEmployees() throws SQLException
    {
        String query = "DELETE FROM employees";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)){
        ps.executeUpdate();
        }
    }
    
    @Override
    // Devuelve UN Employee (no una lista) y recibe el ID a buscar
    public Employee findEmployeeById(int id) throws SQLException
    {
        //Esto solo se necesita si queremos guardar varios empleados o objetos
        //List<Employee> employees = new ArrayList<>();
        
        // La consulta tiene un hueco (?) para el ID que vamos a buscar
        String query = "SELECT id, name, age, email, department, salary FROM employees WHERE id = ?";
        
        // Abrimos la conexión y preparamos la consulta (se cierran solas al salir del try)
        try (Connection con = connect(); 
                PreparedStatement ps = con.prepareStatement(query))
        {   // Rellenamos el hueco 1 con el ID (int, así que setInt)      
            ps.setInt(1, id);
            // Ejecutamos la consulta DESPUÉS de rellenar el hueco
            try (ResultSet rs = ps.executeQuery())
            {   // Como mucho hay una fila, así que usamos if y no while
                if (rs.next())
                {   // Hay fila: construimos el empleado con sus 6 datos y lo devolvemos
                    return new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"),
                        rs.getString("department"), rs.getDouble("salary"));
                }
            }
        }
        return null;
    }
    
    private void assignData(PreparedStatement ps, Employee employee) throws SQLException
    {
        ps.setString(1, employee.getName());
        ps.setInt(2, employee.getAge());
        ps.setString(3, employee.getEmail()); //añado el nuevo atributo con su tipo de dato y el numero de orden
        ps.setString(4, employee.getPhone());
        ps.setString(5, employee.getDepartment());
        ps.setDouble(6, employee.getSalary());
    }
}
