
package com.mycompany.shoppingcartgui;
import java.util.ArrayList;

public class ShoppingCart {
    private ArrayList<Product> Cart = new ArrayList<>();
    
    public void addProduct(Product p){
      Cart.add(p);
    }
    
    public void removeProduct(Product p){
        Cart.remove(p);
    }
    
    public ArrayList<Product> getCart(){
        return Cart;
    }
    
    public double getTotal(){
        double total=0;
        
        for(Product p : Cart){
            total+= p.getPrice();
        }
        return total;
    }
}
