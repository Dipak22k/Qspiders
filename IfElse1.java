import java.util.Scanner;
class IfElse1
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter Your Age:");
		int age = sc.nextInt();
		
		if(age >=18 && age <=100){
			System.out.println("Eligible to Vote");
			}
		else	{
			System.out.println("Not Eligible ");
		}
}
}
