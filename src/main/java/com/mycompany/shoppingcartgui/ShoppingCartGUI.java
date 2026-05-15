

package com.mycompany.shoppingcartgui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class ShoppingCartGUI extends JFrame{
    private DefaultListModel<String> productModel = new DefaultListModel<>();
    private DefaultListModel<String> cartModel = new DefaultListModel<>();
    
    private JList<String> productList;
    private JList<String> cartList;
    
    private ShoppingCart Cart = new ShoppingCart();
    
    private ArrayList<Product> products = new ArrayList<>();
    
    private JLabel totalLabel;
    
    public ShoppingCartGUI(){
       setTitle("Online shopping cart");
       setSize(600, 400);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLayout(new GridLayout(1, 3));
       
       //Products
       products.add(new Product("Laptop", 12000));
       products.add(new Product("Mouse", 250));
       products.add(new Product("Keyboard", 500));
       products.add(new Product("Monitor", 3000));
       
       for(Product p : products){
           productModel.addElement(p.toString());
       }
       
       productList = new JList<>(productModel);
       cartList = new JList<>(cartModel);
       
       //Buttons
       JButton addBtn = new JButton("Add->");
       JButton removeBtn = new JButton("Remove");
       JButton checkoutBtn = new JButton("Checkout");
       
       totalLabel = new JLabel ("Total: R0.00");
       
       //Left panel(products)
       JPanel left = new JPanel(new BorderLayout());
       left.add(new JLabel("Products"), BorderLayout.NORTH);
       left.add(addBtn, BorderLayout.SOUTH);
       
       //Middle panel(Cart)
       JPanel middle = new JPanel(new BorderLayout());
       middle.add(new JLabel("Cart"),BorderLayout.NORTH);
       middle.add(new JScrollPane(cartList), BorderLayout.CENTER);
       
       JPanel midButtons = new JPanel();
       midButtons.add(removeBtn);
       middle.add(midButtons, BorderLayout.SOUTH);
       
       //Right panel(Total)
       JPanel right = new JPanel(new BorderLayout());
       right.add(checkoutBtn, BorderLayout.SOUTH);
       right.add(totalLabel, BorderLayout.NORTH);
       
       add(left);
       add(middle);
       add(right);
       
       //ADD button
       addBtn.addActionListener(e -> {
           int index =  productList.getSelectedIndex();
           if(index != -1){
               Product p = products.get(index);
               Cart.addProduct(p);
               cartModel.addElement(p.toString());
               updateTotal();
           }
           
       });
       
       //Remov Button
       removeBtn.addActionListener(e ->{
           int index = cartList.getSelectedIndex();
           if(index != -1){
               Product p = products.get(index);
               Cart.addProduct(p);
               cartModel.addElement(p.toString());
               updateTotal();
           }
       });
       
       //Checkout button
       checkoutBtn.addActionListener(e ->{
           JOptionPane.showMessageDialog(this," Total Paid: R" + Cart.getTotal(), "Checkout",JOptionPane.INFORMATION_MESSAGE);
       });
       
       setVisible(true);
    }

   
    private void updateTotal(){
        totalLabel.setText("Total: R" + Cart.getTotal());
    }

    public static void main(String[] args) {
       new ShoppingCartGUI();
    }
}

