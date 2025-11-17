package src;

import java.util.Scanner;

public class RecursiveProduct {
    
    public static double productRecursive(double[] numbers, int index) {

       
        if (index == numbers.length) {
            System.out.println("Reached end of array, returning 1.0");
            return 1.0;
        }


        double result = numbers[index] * productRecursive(numbers, index + 1);
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] numbers = new double[5];

        System.out.println("Enter five numbers:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = scanner.nextDouble();
        }

        double product = productRecursive(numbers, 0);

        System.out.println("Final product: " + product);

        scanner.close();
    }
}
