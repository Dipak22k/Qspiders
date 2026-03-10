import java.util.Scanner;
class ReverseNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter str number: ");
		int str = sc.nextInt();
		int reverse = 0;
		int sum = 0;
		for(int i = str; i!=0 ; i/=10){
			int  lastDigit = i%10;
			 reverse = reverse * 10 + lastDigit;
			sum+=lastDigit;
		}
		System.out.println("Reversed Number: "+reverse);
		System.out.print("Sum of digit of reversed Number: "+sum);
	}
}
