package com.indo.string;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeSorting {

	public static void main(String[] args) {
				
		List<Employee> list=new ArrayList<Employee>();
		list.add(new Employee("Amulya",25,12000));
		list.add(new Employee("Bibek",22,12000));
		list.add(new Employee("Sagar",27,15000));
		list.add(new Employee("Rahul",34,11000));
		list.add(new Employee("Akash",28,17000));
		list.add(new Employee("Rakesh",35,20000));

		System.out.println("Sort By Name");
		list.sort(Comparator.comparing(Employee::getName));
		list.forEach(System.out::println);
		
		System.out.println("Sort By Age");
		list.sort(Comparator.comparingInt(Employee::getAge));
		list.forEach(System.out::println);
		
		System.out.println("Sort By Salary");
		list.sort(Comparator.comparingDouble(Employee::getSalary));
		list.forEach(System.out::println);
		
		
		// Filter employees with age > 25
        List<Employee> filteredEmployees = new ArrayList<>();
        for (Employee emp : list) {
            if (emp.getAge() > 25 && emp.getAge() <= 35) {
                filteredEmployees.add(emp);
            }
        }

        System.out.println("Employees with age > 25:");
        for (Employee emp : filteredEmployees) {
            System.out.println(emp);
        }
                
        // Filter employees with age > 25
        List<Employee> filteredEmployeeis = list.stream()
                .filter(emp -> emp.getAge() > 25 && emp.getAge() <= 35)
                .collect(Collectors.toList());

        System.out.println("Employees with age > 25:");
        filteredEmployeeis.forEach(System.out::println);
		
        
        //Employees whose names contain 'am' and start with 'A'
        System.out.println("Employees whose names contain 'am' and start with 'A':");
        for (Employee emp : list) {
            String name = emp.getName().toLowerCase();
            if (name.startsWith("a") && name.contains("am")) {
                System.out.println(emp);
            }
        }
        
        System.out.println("Employees whose names contain <=6 Letters");
        for (Employee emp : list) {
            String name = emp.getName();
            if (name.length()<=6) {
                System.out.println(emp);
            }
        }        
        
	}
}

class Employee {
	private String name;
	private int age;
	private double salary;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Employee() {
		super();
		
	}
	public Employee(String name, int age, double salary) {
		super();
		this.name = name;
		this.age = age;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", age=" + age + ", salary=" + salary + "]";
	}	
}