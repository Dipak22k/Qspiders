import java.util.Scanner;
class KiloToPound
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
	
		for( ; ; ){
		System.out.print("Enter a Pound Value: ");
		double pound = sc.nextDouble();
		
		double kiloConv = pound*0.454;
		
		
		System.out.printf("%n %.2f pound = %.3f kilograms %n",pound,kiloConv);
		}
	}
}
