package com.wipro.pcms.service;

import com.wipro.pcms.util.*;
import java.util.ArrayList;
import com.wipro.pcms.entity.*;

public class CatalogService {

    private ArrayList<Product> products;

    public CatalogService(ArrayList<Product> products) {
        this.products = products;
    }
    public void addProduct(Product product) 
            throws ProductExistesException, CatalogOperationException {

       
        if (product.getProductName() == null || product.getProductName().isEmpty() 
            || product.getPrice() < 0 || product.getStock() < 0) {
            throw new CatalogOperationException(); 
        }

        for (Product p : products) {
            if (p.getProductid().equals(product.getProductid())) {
                throw new ProductExistesException(); 
            }
        }

        products.add(product);
    }

    // Search a product by ID
    public Product searchProduct(String productId) throws ProductNotFoundException {
        for (Product p : products) {
            if (p.getProductid().equals(productId)) {
                return p;
            }
        }
        throw new ProductNotFoundException();
    }

    public void updateProduct(String productId, String newName, double newPrice, int newStock) 
            throws ProductNotFoundException, CatalogOperationException {

        Product product = searchProduct(productId); 

        if (newName == null || newName.isEmpty() || newPrice < 0 || newStock < 0) {
            throw new CatalogOperationException(); 
        }

        product.setProductName(newName);
        product.setPrice(newPrice);
        product.setStock(newStock);
    }

    public void deleteProduct(String productId) throws ProductNotFoundException {
        Product product = searchProduct(productId); 
        products.remove(product);
    }
    public void displayAllProducts() {
        System.out.println("Catalog Products:");
        for (Product p : products) {
            System.out.println("ID: " + p.getProductid() + ", Name: " + p.getProductName() +
                    ", Price: $" + p.getPrice() + ", Stock: " + p.getStock());
        }
    }
}