package TDGCode;

import java.util.Scanner;

public class tdgromanes {
    private static final String BANK_PASSWORD = "SEANPINAKABAYOT";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter bank password: ");
        String inputPassword = scanner.nextLine();
        if (BANK_PASSWORD.equals(inputPassword)) {
            processLoan(scanner);
        } else {
            System.out.println("Access denied.");
        }
        scanner.close();
    }

    private static void processLoan(Scanner scanner) {
        System.out.print("Enter loan amount: ");
        double loanAmount = scanner.nextDouble();
        System.out.print("Enter number of months for repayment: ");
        int months = scanner.nextInt();
        double interestRate = 0.05;
        double totalRepayment = loanAmount * (1 + (interestRate * months / 12));
        System.out.printf("Total repayment amount: %.2f\n", totalRepayment);
    }
}
