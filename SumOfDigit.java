import java.util.Scanner;
class  SumOfDigit
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		//System.out.print("Enter a number (in 0 to 1000): ");
		int num = 1234;
		int rem = 0;
		int sum = 0;
		
		
		rem = num%10;
		sum+=rem;
		num = num/10;

		rem = num%10;
		sum+=rem;
		num/=10;
		
		rem=num%10;
		sum+=rem;
		num/=10;
		
		rem = num%10;
		sum+=rem;
		num/=10;
		
		System.out.println("num : "+num);
		System.out.println("rem: "+rem);
		System.out.println("sum:"+sum);
		}
	}

