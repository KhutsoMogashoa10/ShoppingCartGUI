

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
    private JTextField searchField;
    
    //New input fields
    private JTextField nameField;
    private JTextField priceField;
    
    public ShoppingCartGUI(){
       setTitle("Online shopping cart");
       setSize(700, 480);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLayout(new BorderLayout());
       
       //Default Products
       products.add(new Product("Laptop", 12000));
       products.add(new Product("Mouse", 250));
       products.add(new Product("Keyboard", 500));
       products.add(new Product("Monitor", 3000));
       products.add(new Product("Headphones", 850));
       products.add(new Product("Webcam", 600));
 

       
       for(Product p : products){
           productModel.addElement(p.toString());
       }
       
       productList = new JList<>(productModel);
       cartList = new JList<>(cartModel);
       
       //TOP panel
       JPanel topPanel = new JPanel(new BorderLayout(8, 8));
       topPanel.setBorder(BorderFactory.createTitledBorder("Enter product name: "));
       
       
       JButton searchBtn = new JButton("Add to cart->");
       
       topPanel.add(searchField,BorderLayout.CENTER);
       topPanel.add(searchBtn, BorderLayout.EAST);
       
       //Search/enter button
       searchBtn.addActionListener(e -> addByName());
       
       //allow pressing enter in the text field
       searchField.addActionListener(e -> addByName());
       
       searchField.addKeyListener(new KeyAdapter(){
           public void keyReleased(KeyEvent e){
               filterProductList(searchField.getText());
           }
       });
       
       
        //Center - Three columns
       JPanel centerPanel = new JPanel(new GridLayout(1,3,10,10));
       centerPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
       
       //Left panel(products)
       JButton addBtn = new JButton("Add selected");
       JPanel left = new JPanel(new BorderLayout(4,4));
       left.setBorder(BorderFactory.createTitledBorder("Available products"));
       left.add(new JScrollPane(productList), BorderLayout.CENTER);
       left.add(addBtn, BorderLayout.SOUTH);
       
       //Middle panel(Cart)
      JButton removeBtn = new JButton("Remove selected");
      JPanel middle = new JPanel(new BorderLayout(4,4));
      middle.setBorder(BorderFactory.createTitledBorder("Your Cart"));
      middle.add(new JScrollPane(cartList),BorderLayout.CENTER);
      middle.add(removeBtn,BorderLayout.SOUTH);
       
       //Right panel(Total)
        totalLabel = new JLabel("Total: R0.00", SwingConstants.CENTER);
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        JButton checkoutBtn = new JButton("Checkout");
        JButton clearBtn = new JButton("Clear Cart");
 
        JPanel right = new JPanel(new BorderLayout(4, 4));
        right.setBorder(BorderFactory.createTitledBorder("Summary"));
        right.add(totalLabel, BorderLayout.CENTER);
 
        JPanel rightButtons = new JPanel(new GridLayout(2, 1, 4, 4));
        rightButtons.add(checkoutBtn);
        rightButtons.add(clearBtn);
        right.add(rightButtons, BorderLayout.SOUTH);

       
       centerPanel.add(left);
       centerPanel.add(middle);
       centerPanel.add(right);
     
       //ADD selected button
       addBtn.addActionListener(e -> {
           int index =  productList.getSelectedIndex();
           if(index != -1){
               //Find matching product from filtered list
               String selected = productModel.getElementAt(index);
              Product p = findProductByDisplay(selected);
               if(p != null){
               Cart.addProduct(p);
               cartModel.addElement(p.toString());
                updateTotal();
           }
           }else{
                JOptionPane.showMessageDialog(this, "Please select a product from the list.", "No selection", JOptionPane.WARNING_MESSAGE);
           }
           
       });
       
       //Remove from cart Button
       removeBtn.addActionListener(e ->{
           int index = cartList.getSelectedIndex();
           if(index != -1){
               String selected = cartModel.getElementAt(index);
               Product p = findProductByDisplay(selected);
               if (p != null){
               Cart.removeProduct(p);
               cartModel.remove(index);
               updateTotal();
           }
           }else{
               JOptionPane.showMessageDialog(this, "Please select an item in the cart to remove.", "No selection",JOptionPane.WARNING_MESSAGE);
           }
       });
       
       //Checkout button
       checkoutBtn.addActionListener(e ->{
           if(cartModel.isEmpty()){
              JOptionPane.showMessageDialog(this, "Your cart is empty!", "Checkout ", JOptionPane.WARNING_MESSAGE);
           }else{
            JOptionPane.showMessageDialog(this," Total Paid: R" + Cart.getTotal(), "Checkout",JOptionPane.INFORMATION_MESSAGE);
            cartModel.clear();
            Cart.clearCart();
            updateTotal();
           } 
       });
       
       //Clear cart button
       clearBtn.addActionListener(e -> {
            cartModel.clear();
            Cart.clearCart();
            updateTotal();
        });
 
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
 
        setVisible(true);
    }
       
 //Add product by typed name
 private void addByName(){
     String typed = searchField.getText().trim().toLowerCase();
     if(typed.isEmpty()){
         JOptionPane.showMessageDialog(this,"Please type a product name.", "Empty field",JOptionPane.WARNING_MESSAGE);
         return;
     }
     Product found = null;
     for(Product p : products){
         if(p.getName().toLowerCase().contains(typed)){
             found = p;
             break;
         }
     }
     if (found !=null){
         Cart.addProduct(found);
         cartModel.addElement(found.toString());
         updateTotal();
         searchField.setText("");
         filterProductList("");//reset filter
     }else{
         JOptionPane.showMessageDialog(this, "Product\""+ searchField.getText()+ "\" not found.\n Check the available product list.",
                 "Not found", JOptionPane.ERROR_MESSAGE);
     }
 }


   
    //Filter product list as user types
    private void filterProductList(String query){
        productModel.clear();
        for(Product p : products){
            if( p.getName().toLowerCase().contains(query.toLowerCase())){
                productModel.addElement(p.toString());
        }
    }
    }
    
    //Find product object by its display String
    private Product findProductByDisplay(String display){
        for(Product p : products){
            if(p.toString().equals(display))return p;
            }
        return null;
        }
   

   
    private void updateTotal(){
        totalLabel.setText("Total: R" + Cart.getTotal());
    }

    public static void main(String[] args) {
      SwingUtilities.invokeLater(ShoppingCartGUI::new);
    }

}


