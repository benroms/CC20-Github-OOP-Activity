package studentactcc11;

import java.util.Scanner;

public class activitystudents {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Task 1: Greet Students
        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();
        
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("Welcome");
        }

        // Task 2: Factorial of a number
        System.out.print("Enter a number to find factorial: ");
        int num = sc.nextInt();
        long factorial = 1;
        
        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }
        
        System.out.println("Factorial of " + num + " is: " + factorial);
        
        // Task 3: Sum of first 10 natural numbers
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        
        System.out.println("The sum of the first 10 natural numbers is: " + sum);
        
        sc.close();
    }
}
