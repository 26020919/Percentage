/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages.java;

/**
 *
 * @author mulau
 */
public class PercentagesJava {

    public static void main(String[] args) {
        //Assign values to two double variables
        double num1 = 2.0;
        double num2 = 5.0;
        
        //First call:num1 as a percentage of num2
        computePercent(num1,num2);
        
        //Second call:values passed in reverse order
        computePercent(num2,num1);
    }
    //Method to compute and display the percentage statement
    public static void computePercent(double first,double second){
        double percentage = (first/second)*100;
        
        System.out.println(first +" is " + percentage + " percent of " +second);
    }
}
