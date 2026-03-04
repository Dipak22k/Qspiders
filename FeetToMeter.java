import java.util.Scanner;
class FeetToMeter 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a Feet Value: ");
		double feet = sc.nextDouble();
		
		double MeterConv = feet*0.305;
		
		
		System.out.printf("%n %.2f Feet = %.4f Meter",feet,MeterConv);
		
	}
}
