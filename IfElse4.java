import java.util.Scanner;
class IfElse4
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter Year :");
		int year = sc.nextInt();
		
		
		
		if(year %4 == 0 && !(year % 100 == 0 ) || year %400 ==0){
			
			System.out.println("It's A Leap Year ! : "+year);
			}
		else	{
			System.out.println("It's Not A  Leap Year ! : "+year);
		}
}
}
