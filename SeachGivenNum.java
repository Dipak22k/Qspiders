import java.util.Scanner;
class SeachGivenNum
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		int lastD = 0;
		System.out.println("Enter a num: ");
		int num = sc.nextInt();
		
		System.out.println("Enter a digit: ");
		int digit = sc.nextInt();
		
		for (int i = num;i!=0 ;num/=10)
		{
			 lastD = i%10;
			
			
		}
		if(lastD == digit){
			System.out.println("Match Found");
		}
		else {
			System..out.println("Not found");
		}
		
	}
}

