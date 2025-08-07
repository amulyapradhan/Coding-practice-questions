package com.indo.java8;

import java.util.*;

class StudentSetExample {
    private int id;
    private String name;
 
    public StudentSetExample(int id, String name) {
        this.id = id;
        this.name = name;
    }
 
    // Getters (optional, used for printing)
    public int getId() {
        return id;
    }
 
    public String getName() {
        return name;
    }
   
    @Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentSetExample other = (StudentSetExample) obj;
		return id == other.id && Objects.equals(name, other.name);
	}

	// For printing
    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}
public class Student {
    public static void main(String[] args) {
        Set<StudentSetExample> studentSet = new HashSet<>();
 
        studentSet.add(new StudentSetExample(1, "Alice"));
        studentSet.add(new StudentSetExample(2, "Bob"));
        studentSet.add(new StudentSetExample(3, "Charlie"));
        studentSet.add(new StudentSetExample(1, "Alice")); 
 
        // Print all students
        for (StudentSetExample student : studentSet) {
            System.out.println(student);
        }
    }
}
