package edu.jspiders.class_object_runtime_polymorphism.java_app;

import edu.jspiders.class_object_runtime_polymorphism.entity.Product;

public interface JavaApp {
	public static void execution() {
		Product product1 = new Product(1, "Pencil", "Apsara", 29.99);
		System.out.println(product1);
		
		Product product2 = new Product(1, "Pencil", "Apsara", 29.99);
		System.out.println(product2);
		
		System.out.println(product1.equals(product2));
		
		System.out.println(product1.hashCode());
		System.out.println(product2.hashCode());
	}
}