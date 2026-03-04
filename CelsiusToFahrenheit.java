import java.util.Scanner;
class CelsiusToFahrenheit 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		//user input for celsius
		System.out.print("Enter the Celsius (Deg):");
		double celsius = sc.nextDouble();
		
		double Fahrenheit = (celsius *1.8)+32;
		
		System.out.printf("%n %.3f Celsius = %.3f Fahrenheit",celsius,Fahrenheit);
	}
}
