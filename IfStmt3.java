import java.util.Scanner;

class IfStmt3 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Bill Amount:");
		double amt = sc.nextDouble();
		
		sc.nextLine();
		System.out.println("Customer Type:");
		String mode = sc.nextLine();
		
		if(mode.equalsIgnoreCase("Student") && amt > 3000){
			amt -= amt*0.3;
			System.out.println("30% Discount Applied");
	}
	System.out.println("Your Bill Amount is : "+amt);
}
}
