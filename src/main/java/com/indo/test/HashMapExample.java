package com.indo.test;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Employee {
    private final int id;
    private final String name;

    // Constructor
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Overriding equals() method
    @Override
    public boolean equals(Object obj) {
        // Check if the object is compared to itself
        if (this == obj) return true;
        // Check if the object is an instance of Employee
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return id == employee.id && Objects.equals(name, employee.name);
    }

    // Overriding hashCode() method
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    // Getters (for testing)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

public class HashMapExample {
    public static void main(String[] args) {
        // Create a HashMap where Employee is the key
        Map<Employee, String> employeeMap = new HashMap<>();

        // Create Employee objects
        Employee emp1 = new Employee(1, "John");
        Employee emp2 = new Employee(1, "John");
        Employee emp3 = new Employee(2, "Alice");

        // Put Employees into HashMap
        employeeMap.put(emp1, "HR");
        employeeMap.put(emp2, "Finance");
        employeeMap.put(emp3, "IT");

        // Display the map
        for (Map.Entry<Employee, String> entry : employeeMap.entrySet()) {
            System.out.println("Employee: " + entry.getKey().getName() + ", Department: " + entry.getValue());
        }

        // Check if two different Employee objects with same ID and name are considered equal
        System.out.println("\nAre emp1 and emp2 equal? " + emp1.equals(emp2));
    }
}

