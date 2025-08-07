package com.indo.string;

 class Test333 {
	   String name="amulya";
	   
	   public void eat() {
		   System.out.println(name);
	   }
	 }

 class Cat extends Test333{
		 public void bark() {
			 System.out.println(name);
		 }
		 
		 public void fetchToy(String toy) throws Exception{
			 if( toy==null) {
				 throw new Exception("toy cannot be null");
			 }
		 } 
		 public static void main(String[]args) {
				 Cat cat =new Cat();
				    cat.bark();		 
		 
			 try {
				 cat.fetchToy(null);
			 }catch(Exception e) {
				 System.out.println("caught an error"+e.getMessage());
			 }
		   }
	   }
	