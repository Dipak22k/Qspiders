import java.util.Scanner;
class AreaAndPeri 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		
		System.out.print("Enter a radius: ");
		double radius = sc.nextDouble();
		
		double perimeter = 2 * 3.14 * radius;
		
		double area = 3.14 * radius * radius ;
		
		System.out.printf("The perimeter is : %.3f %n",perimeter);
		System.out.printf("The area of the Circcle is: %.3f",area);
	}
}
