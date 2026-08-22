/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.percentages.java;

/**
 *
 * @author mulau
 */
import java.util.Scanner;

public class Percentages2 {
    public static void main(String[]args){
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the first number: ");
        double num1 = input.nextDouble();
        
        System.out.print("Enter the second number: ");
        double num2 = input.nextDouble();
        
        //Correctly calls the void method to print the result
        computePercent(num1,num2);
        
        input.close(); 
    }
    public static void computePercent(double first,double second){
        double percentage = (first/second)*100;
        
        System.out.println(first + " is " + percentage + " percent of " + second + ".");
    }
    
}
