package com.vcubelabtask;
/*Create a Book class with instance variables title (String) and price (double). 
 * Write a parameterized constructor where the parameter names are identical to the
 * instance variable names, and write a display() method to print the book details.*/
public class BookDetails {
	String Title;
	Double Price;
	BookDetails(String Title,Double Price){
		this.Title=Title;
		this.Price=Price;
	}
	public static void main(String[] args) {
		BookDetails ob1=new BookDetails("HarryPrterStorey-Book",150.00);
		ob1.bookInfo();
	}
	void bookInfo() {
		System.out.println("Title of the book: "+Title);
		System.out.println("Price of the "+Title+ ": " +Price);
	}

}
