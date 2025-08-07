package com.indo.test;

public class Test3333 {
    String name = "amulya";

    public void eat() {
        System.out.println(name);
    }

    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.bark();

        try {
            cat.fetchToy(null);
        } catch (Exception e) {
            System.out.println("Caught an error: " + e.getMessage());
        }
    }
}

class Cat extends Test3333 {
    public void bark() {
        System.out.println(name);
    }

    public void fetchToy(String toy) throws Exception {
        if (toy == null) {
            throw new Exception("toy cannot be null");
        }
    }
}
