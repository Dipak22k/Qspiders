import java.util.Scanner;
class MAR_19_STRONGNUMBER 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter a num: ");
		int num = sc.nextInt();
		int count = 0;
		
		for (int i = num;i!=0 ;i/=10 )
		{
			last = i%10;
			int fact = 1;
			count++;
		}
		for (int i = num;i!=0 ;i/=10 )
		{
			fact*=last;
			int sum =0;
			int lastD = fact%10;
		}
		
		
	}
}
