package model;

public class Employee extends Person
{
    private String department;
    private double salary;

    public Employee(int id, String name, int age, String email, String phone, String department, double salary)//ponemos el atributo de la otra clase
    {
        super(id, name, age, email, phone);//heredamos el nuevo atributo de la otra clase
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment()
    {
        return department;
    }

    public void setDepartment(String department)
    {
        this.department = department;
    }

    public double getSalary()
    {
        return salary;
    }

    public void setSalary(double salary)
    {
        this.salary = salary;
    }
    
    @Override
    public String toString()
    {
        return "Employee{" + "id=" + getId() + ", name=" + getName() + ", age=" + getAge() + ", email=" + getEmail() + ", phone=" + getPhone() + ", department=" + department + ", salary=" + salary + '}';
    }//Añadimos el nuevo atributo para que se imprima y se muestre
}
