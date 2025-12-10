package com.wipro.pcms.util;

public class CatalogOperationException extends Exception{
	private static final long serialVersionUID = 1L;

	public CatalogOperationException()
     {
    	 super("empty product names or negative values");
     }
}
