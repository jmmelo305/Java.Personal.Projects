/*
 * Programmer: Jose Melo
 * Program: Simple Calculator
 * Purpose: A program that does basic arithmetic operations
 * Date: 11/8/2025
 * Time: Start = 5:14PM | End = 5:51PM
 */


import java.util.Scanner;

public class MeloPersonalCalc{
    public static void main(String [] args){
        double num1;
        double num2;
        String operation;

        try (Scanner input = new Scanner (System.in)) {
            System.out.println("Enter first number");
            num1 = input.nextDouble();
            System.out.println();
            System.out.println("Enter second number");
            num2 = input.nextDouble();
            System.out.println();
            System.out.println("Choose operation: Add, Multiply, Divide, Subtract");
            operation = input.next();
        }

        
        if ("subtraction".equals(operation.toLowerCase()) || "sub".equals(operation.toLowerCase())){
            System.out.println("You have chosen: " + operation);
            System.out.println("Your answer is: " + subtraction(num1, num2));
        }


        if ("addition".equals(operation.toLowerCase()) || "add".equals(operation.toLowerCase())){
            System.out.println("You have chosen: " + operation);
            System.out.println("Your answer is: " + addition(num1, num2));

        }

        if ("multiplication".equals(operation.toLowerCase()) || "mult".equals(operation.toLowerCase())){
            System.out.println("You have chosen: " + operation);
            System.out.println("Your answer is: " + multiplication(num1, num2));
        }

        if ("division".equals(operation.toLowerCase()) || "divide".equals(operation.toLowerCase())){
            System.out.println("You have chosen: " + operation);
            System.out.println("Your answer is: " + division(num1, num2));
        }
    }

    //Basic Mathematic Arithmetic Operations
    public static double subtraction(double num1, double num2){
        double calc;
        calc = num1 - num2;
        return calc;
    }

    public static double addition(double num1, double num2){
        double calc;
        calc = num1 + num2;
        return calc;
    }

    public static double multiplication (double num1, double num2){
        double calc;
        calc = num1 * num2;
        return calc;

    }

    public static double division (double num1, double num2){
        double calc;

        if (num1 == 0 || num2 == 0){
            System.out.println("Can not divide by zero: Undefined");
            return 0;
        }
        calc = num1 / num2; 
        return calc;
    }
}