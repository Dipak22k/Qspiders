import java.util.Scanner;

class IfStmt2 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Bill Amount:");
		double amt = sc.nextDouble();
		
		sc.nextLine();
		System.out.println("Payment Mode:");
		String mode = sc.nextLine();
		
		if(mode.equalsIgnoreCase("UPI") && amt > 5000){
			amt -= amt*0.1;
			System.out.println("10% Discount Applied");
	}
	System.out.println("Your Bill Amount is : "+amt);
}
}
