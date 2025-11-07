package collegeappli;



import java.util.Scanner;

public class activityromanes {
	        Scanner scan = new Scanner(System.in);

	        System.out.println("Choose an option");
	        System.out.println("1. Greet Students");
	        System.out.println("2. Calculate Factorial");
	        System.out.println("3. Sum of First 10 Natural Numbers");
	        System.out.print("Enter your choice (1-3): ");
	        
	        int choice = scan.nextInt();

	        switch (choice) {
	            case 1:
	                System.out.print("Enter the number of students: ");
	                int numberOfStudents = scan.nextInt();
	                for (int i = 0; i < numberOfStudents; i++) {
	                    System.out.println("Welcome");
	                }
	                break;

	            case 2:
	                System.out.print("Enter a number to find its factorial: ");
	                int number = scan.nextInt();
	                long factorial = 1;
	                for (int i = 1; i <= number; i++) {
	                    factorial *= i;
	                }
	                System.out.println("Factorial of " + number + " is: " + factorial);
	                break;

	            case 3:     
	                int sum = 0;
	                for (int i = 1; i <= 10; i++) {
	                    sum += i;
	                }
	                System.out.println("The sum of the first 10 natural numbers is: " + sum);
	                break;

	            default:
	                System.out.println("Invalid choice! Please select between 1 and 3.");
	        }
	        scan.close();
	    

