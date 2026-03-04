import java.util.Scanner;

class IfStmt4
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Festival Type:");
		String fest = sc.nextLine();
		
		System.out.println("Enter Price:");
		double price = sc.nextDouble();
		
		if(fest.equalsIgnoreCase("Diwali") && price > 8000){
			price -= price*0.25;
			System.out.println("Congratulations ! , 25% Discount Applied");
	}
	System.out.println("Your Ticket Amount is : "+price);
}
}
