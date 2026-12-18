package Wildcard_Generics;

import java.util.ArrayList;
import java.util.List;

class Employee {
}

class Manager extends Employee {
}

public class LowerBounded {
    public static void addEmployee(List<? super Manager> list) {
    list.add(new Manager());
    System.out.println("Manager added successfully");
}
    public static void main(String[] args) {
        List<Manager> managers = new ArrayList<>();
        List<Employee> employees = new ArrayList<>();
        List<String> names = new ArrayList<>();
        List<Object> objects = new ArrayList<>();

        addEmployee(managers);  // Works
        addEmployee(employees);// Works
//        addEmployee(names);  Not Working
        addEmployee(objects);   // Works
    }
}
