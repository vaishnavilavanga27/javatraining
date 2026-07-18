import java.util.Scanner;
import java.util.InputMismatchException;

public class ATMWithdrawal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int balance = 10000;

        try {
            System.out.println("===== ATM Withdrawal System =====");
            System.out.print("Enter withdrawal amount: ");

            int amount = sc.nextInt();

            if (amount <= 0) {
                System.out.println("Amount should be greater than 0.");
            } 
            else if (amount > balance) {
                System.out.println("Insufficient Balance.");
            } 
            else {
                balance = balance - amount;
                System.out.println("Withdrawal Successful!"); 
                System.out.println("Remaining Balance: ₹" + balance);
            }
        }

        catch (InputMismatchException e) {
            System.out.println("Invalid Input! Please enter numbers only.");
        }

        finally {
            System.out.println("Thank you for using our ATM.");
            sc.close();
        }
    }
}