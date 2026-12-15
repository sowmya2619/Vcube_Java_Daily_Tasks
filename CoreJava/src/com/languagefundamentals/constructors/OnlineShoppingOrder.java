package com.languagefundamentals.constructors;
/*
 * 5. Online Shopping Order
Create a parent class Order and child class OnlineOrder.
Requirements:
- Order ID
- Customer Name
- Product Name
- Product Price
- Delivery Charge
Use super() and this() appropriately. Calculate the final bill.
 */
public class OnlineShoppingOrder {
	public static void main(String args[]) {
		OnlineOrder o1=new OnlineOrder("anandh","Laptop",50000.00);
		o1.orderDetails();
		
	}
}
class Order{
	Integer OrderId;
	Double DeliveryCharge;
	Order(Integer OrderId,Double DeliveryCharge){
		this.OrderId=OrderId;
		this.DeliveryCharge=DeliveryCharge;
	}
	
}
class OnlineOrder extends Order{
	String CustomerName;
	String ProductName;
	Double ProductPrice;
	OnlineOrder(String CustomerName, String ProductName, Double ProductPrice){
		super(101,100.00);
		this.CustomerName=CustomerName;
		this.ProductName=ProductName;
		this.ProductPrice=ProductPrice;
	}
	Double totalBill() {
		return this.ProductPrice+super.DeliveryCharge;
	}
	void orderDetails() {
		System.out.println("OrderId :"+OrderId);
		System.out.println("CustomerName :"+CustomerName);
		System.out.println("ProductName :"+ProductName);
		System.out.println("ProductPrice :"+ProductPrice);
		System.out.println("DeliveryCharges :"+DeliveryCharge);
		System.out.println("TotalBill :"+totalBill());
	}
	
}
