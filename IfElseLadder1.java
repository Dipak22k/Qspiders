import java.util.Scanner;
class IfElseLadder1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter Electricity Consumed: ");
		double elect = sc.nextDouble();
		
		
		
		if(elect <= 50) {
			
			elect *= 1.5;
			
			System.out.println("Your Electricity Bill is: "+elect);	
	}
		
		else if(elect >= 51 &&  elect <=150) {
			
			elect *= 3;
			
			System.out.println("Your Electricity Bill is: "+elect);	
	}
	
		
		else if(elect >= 151 &&  elect <=300) {
			
			elect *= 5;
			
			System.out.println("Your Electricity Bill is: "+elect);	
	}
	else if(elect >= 300) {
			
			elect *= 8;
			
			System.out.println("Your Electricity Bill is: $"+elect);	
	}
}
}