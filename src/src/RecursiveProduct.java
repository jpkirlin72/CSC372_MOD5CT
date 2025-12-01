package src;

import java.util.Scanner;

public class RecursiveProduct {

    public static double productRecursive(double[] numbers) {
        return productRecursive(numbers, 0);
    }

   
    private static double productRecursive(double[] numbers, int index) {

        if (index >= numbers.length) {
            return 1.0;
        }

        
        return numbers[index] * productRecursive(numbers, index + 1);
    }

    // Helper method to read a specific number of doubles from the user
    private static double[] readNumbers(Scanner scanner, int count) {
        double[] numbers = new double[count];

        for (int i = 0; i < count; i++) {
            while (true) {
                System.out.print("Number " + (i + 1) + ": ");
                if (scanner.hasNextDouble()) {
                    numbers[i] = scanner.nextDouble();
                    break;
                } else {
                    System.out.println("Invalid input. Please enter a numeric value.");
                    scanner.next(); 
                }
            }
        }

        return numbers;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Allow user to decide how many numbers to multiply
        System.out.print("How many numbers would you like to multiply? ");
        int count = scanner.nextInt();

        System.out.println("Enter " + count + " numbers:");
        double[] numbers = readNumbers(scanner, count);

        double product = productRecursive(numbers);

        System.out.println("Product of all numbers: " + product);

        scanner.close();
    }
}
