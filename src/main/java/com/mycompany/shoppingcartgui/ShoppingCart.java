
package com.mycompany.shoppingcartgui;
import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<Product> Cart = new ArrayList<>();
    
    public void addProduct(Product p){
      Cart.add(p);
    }
    
    public void removeProduct(Product p){
        //Remove by name match
        Cart.removeIf(item -> item.getName().equals(p.getName()));
    }
    
    public void clearCart(){
        Cart.clear();
    }
    
    public double getTotal(){
        double total=0;
        
        for(Product p : Cart){
            total+= p.getPrice();
        }
        return total;
    }
    
    
}
