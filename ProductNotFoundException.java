package com.wipro.pcms.util;

public class ProductNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;

public ProductNotFoundException()
   {
	   super("product not found");
   }
}
