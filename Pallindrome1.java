import java.util.Scanner;
class Pallindrome1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		int originalNum  = num;
		int reverse = 0;
		for(int i = num; i!=0 ; i/=10){
			int lastDigit = i%10;
			reverse = reverse * 10 + lastDigit;
			
		}
		if(originalNum == reverse){
			System.out.println("It is Pallindrome : "+reverse);
		}	
		else {
			System.out.println("It's not a Pallindrome: "+reverse);
		}
	}
}
