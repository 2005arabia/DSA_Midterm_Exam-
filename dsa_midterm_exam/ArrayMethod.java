/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa_midterm_exam;

import java.util.Random;

/**
 *
 * @author User
 */
public class ArrayMethod {
     public static void main(String[] args) {
        // TODO code application logic here
//        To declare an array
//        data-type[] identifier = new data-type[length]
      int [] quantities = new int [20];
      double[] prices = {12.4, 11.09, 1.5 ,2.6};
      
//        System.out.println(quantities. length);
//        System.out.println(prices.length);
//        
        System.out.println(prices[1]);
        System.out.println(prices[2]);
        System.out.println(prices[3]);
        
   //   shortcut for loop ( for + tab key)
        quantities[0] = 20;
        quantities[19] = 678;
        for (int i = 0; i < quantities.length; i++) {
            System.out.print(quantities[i]+" ");
            
        }
        System.out.println();
        for (double price : prices) {
            System.out.println(price + " ");
            
        }
        System.out.println("\n Filling with random nos");
        Random random = new Random();
        for (int i = 0; i < quantities.length; i++) {
            int n = random.nextInt(1, 51);
            quantities[i] = n;
        }
        
        for (int quantity : quantities) {
            System.out.println(quantity + " ");
            
        }
        
        computeSum(quantities);
                
        }

    private static void computeSum(int[] quantities) {
        int sum = 0;
        for (int quantity : quantities) {
            sum += quantity;
            
        }
        System.out.println("\nSUM: " + sum); 
    }
    
}
