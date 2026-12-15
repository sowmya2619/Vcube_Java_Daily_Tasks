package com.vcubelabtask;
/*
 * Create a Product class with productName and price. 
 * Inside the parameterized constructor and print the data by using display() method*/
public class Product {
	String ProductName;
	Double Price;
	Product(String ProductName,Double Price){
		this.ProductName=ProductName;
		this.Price=Price;
	}
	public static void main(String[] args) {
		Product p=new Product("Mobile",20000.0);
		p.display();
		

	}
	void display() {
		System.out.println("ProductName :"+ProductName);
		System.out.println("Product Price :"+Price);
	}

}
