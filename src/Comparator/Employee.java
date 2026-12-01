package Comparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString()
    {
     return "Employee{Id="+id+", Name="+name+", Salary="+salary+"}";
    }

    public static void main(String[] args) {
        List<Employee> emp = new ArrayList<>();
        emp.add(new Employee(1,"Ram", 5000));
        emp.add(new Employee(2, "Shyam",3500));
        emp.add(new Employee(3,"Nam", 4000));

        emp.sort(Comparator.comparingDouble(Employee::getSalary));

        for (Employee e : emp)
        {
            System.out.println(e);
        }
    }
}
