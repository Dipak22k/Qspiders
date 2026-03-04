import java.util.Scanner;
class IfElse
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter A Number:");
		int num = sc.nextInt();
		
		if(num%4==0 && num%6==0){
			System.out.println("Number is Divisible by 4 and 6 : "+num);
			}
		else	{
			System.out.println("Number is Not Divisible by 4 and 6 : "+num);
		}
}
}
