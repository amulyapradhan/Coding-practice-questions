package com.indo.test;

public class A {
public static int a;
}

class B{
	public static void main(String[] args) {
        A a1 = new A();         
        System.out.println((a1.a = 100) + "," + (a1.a = 200));            
    }
	
	public int Main() {
		A a1 = new A();		
		return a1.a=10;		
	}	
}
