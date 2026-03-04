import java.util.Scanner;
class Financial 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Subtotal amt: ");
		double subtotal = sc.nextDouble();
		
		System.out.print("Enter the tip Rate (in %) : ");
		double TipRate = sc.nextDouble();
		
		//conversion percentage to decimal
		double tip = subtotal*(TipRate/100) ;//0.15
			
			
		double total = subtotal + tip;
		System.out.println("The tip is: "+ tip);
		System.out.print("your total is "+ total);
	}
}
