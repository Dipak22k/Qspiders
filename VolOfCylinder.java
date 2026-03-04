import java.util.Scanner;
class VolOfCylinder 
{
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		
		//user input for height and radius
		System.out.print("Enter a radius and height of a Cylinder: ");
		double radius = sc.nextDouble();
		double height = sc.nextDouble();
		
		double area = 3.14 *radius*radius;
		double volume = area * height;
		
		System.out.printf("The area is : %.3f %n",area);
		System.out.printf("The Volume is : %.3f",volume);
		
	}
}
