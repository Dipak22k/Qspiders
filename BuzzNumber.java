import java.util.Scanner;
class BuzzNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a num: ");
		int num = sc.nextInt();
		
		if(num%7==0 && num%10 == 7){
			System.out.println("it's divisible by 7 and ends with 7");
		}
		else {
			System.out.println("It's not divisible by 7");
		}
	}
}
