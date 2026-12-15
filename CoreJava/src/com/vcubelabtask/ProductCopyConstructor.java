package com.vcubelabtask;


/*
 * Create a Product class with productName and price.\
 * Inside the parameterized constructor and print the data by using display() method*/

public class ProductCopyConstructor {
	String ProductName;
	Double Price;
	ProductCopyConstructor(){
		
	}
	ProductCopyConstructor(String ProductName){
		this.ProductName=ProductName;
	}
	ProductCopyConstructor(String ProductName,Double Price){
		this("unknown");
		this.ProductName=ProductName;
		this.Price=Price;
		
	}
	ProductCopyConstructor(ProductCopyConstructor p1){
		this.ProductName=p1.ProductName;
		this.Price=p1.Price;
		
	}
	public static void main(String[] args) {
		ProductCopyConstructor p1=new ProductCopyConstructor();
		p1.productInfo();
		ProductCopyConstructor p3=new ProductCopyConstructor("Laptop",50000.00);
		p3.productInfo();
		ProductCopyConstructor p2=new ProductCopyConstructor(p3);
		p2.productInfo();
	}
	void productInfo() {
		System.out.println("Product Name :"+ProductName);
		System.out.println("Product Price :"+Price);
	}
}
