package com.wipro.pcms.entity;

public class Product {
      private String productid;
      private String productName;
      private double price;
      private int stock;
	public  Product(String productid, String productName, double price, int stock) {
		super();
		this.productid = productid;
		this.productName = productName;
		this.price = price;
		this.stock = stock;
	}
	public String getProductid() {
		return productid;
	}
	public void setProductid(String productid) {
		this.productid = productid;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	@Override
	public String toString() {
		return "Product [productid=" + productid + ", productName=" + productName + ", price=" + price + ", stock="
				+ stock + "]";
	}
      
      
	

	

}
