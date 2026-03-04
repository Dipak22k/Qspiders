import java.util.Scanner;

class IfStmt5
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Age:");
		int age = sc.nextInt();
		
		sc.nextLine();
		System.out.println("Ticket amount:");
		int amt = sc.nextInt();
		
		if(age > 65 && age<=100){
			amt -= amt*0.5;
			System.out.println("Congratulations ! You're Senior Citizen . 50% Discount Applied");
	}
	System.out.println("Your Ticket Amount is : "+amt);
}
}
