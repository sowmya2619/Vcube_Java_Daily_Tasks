package com.languagefundamentals.constructors;
/*5. Product Inventory

Create a Product class with:
- Product ID
- Product Name
- Price
- Quantity
Requirements:
- Create a product with default values.
- Create another product with user-provided values.
- Calculate total inventory value.*/
public class ProductInventory {
	Integer ProductId;
	String ProductName;
	Double Price;
	int Quantity;
	ProductInventory(){
		ProductId=101;
		ProductName="5star";
		Price=5.0;
		Quantity=10;
	}
	ProductInventory(Integer ProductId,String ProductName,Double Price,int Quantity){
		this.ProductId=ProductId;
		this.ProductName=ProductName;
		this.Price=Price;
		this.Quantity=Quantity;
	}
	public static void main(String[] args) {
		ProductInventory ob1=new ProductInventory();
		ob1.display();
		ProductInventory ob2=new ProductInventory(102,"DairyMilk",10.00,5);
		ob2.display();

	}
	double getQuantity() {
		return this.Quantity*this.Price;
	}
	void display() {
		System.out.println(ProductId);
		System.out.println(ProductName);
		System.out.println(Price);
		System.out.println(getQuantity());
		System.out.println("-------------------------");
	}

}
