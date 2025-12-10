package com.wipro.pcms.util;

public class ProductExistesException extends Exception{
	private static final long serialVersionUID = 1L;

	public ProductExistesException()
       {
    	   super("product with this id already exists");
       }
       
}
