import java.util.Scanner;
class IfElse3
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter Bill Amount:");
		double billAmt = sc.nextDouble();
		
		
		
		if(billAmt > 10000){
			billAmt-=billAmt*0.20;
			System.out.println("Congrats! 20% Discount Applied , Your Bill Amount is : "+billAmt);
			}
		else	{
			billAmt-=billAmt*0.05;
			System.out.println("Congrats! 5% Discount Applied , Your Bill Amount is "+billAmt);
		}
}
}
