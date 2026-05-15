
package com.mycompany.shoppingcartgui;

public class Product {
    private String name;
    private double price;
    
    public Product(String name, double prices){
        this.name= name;
        this.price= price;
    }
    
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return price;
    }
    
    public String toString(){
        return name + " R" + price;
    }
    
    
}
