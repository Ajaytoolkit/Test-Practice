package Comparable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1,"John", 5000));
        employees.add(new Employee(2,"Alice",7500));
        employees.add(new Employee(3,"Bob", 4500));
//sort employees using comparable
        Collections.sort(employees);
//Display sorted list
        System.out.println("Employees sorted by salary");

        for (Employee e : employees)
        {
            System.out.println(e);
        }

    }
}
