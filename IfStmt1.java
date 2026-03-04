import java.util.Scanner;

class IfStmt1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your price:");
        double amt = sc.nextDouble();

        sc.nextLine(); // consume leftover newline

        System.out.println("Enter payment mode:");
        String mode = sc.nextLine();

        if (mode.equalsIgnoreCase("CreditCard") && amt > 15000) {
            amt -= amt * 0.5;
            System.out.println("50% Discount applied");
        }

        System.out.println("Your Bill is : " + amt);
    }
}
	