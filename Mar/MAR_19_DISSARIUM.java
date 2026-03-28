import java.util.Scanner;

class MAR_19_DISSARIUM 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a num1: ");
		int num = sc.nextInt();
		
		int count = 0;
		
		// Count digits
		for (int i = num ; i != 0 ; i /= 10 )
		{
			count++;
		}
		
		int sum = 0;
		
		// Calculate Disarium sum
		for (int i = num ; i != 0 ; i /= 10 )
		{
			int last = i % 10;
			
			int power = 1;
			
			for (int j = 0 ; j < count ; j++)
			{
				power *= last;
			}
			
			sum += power;
			count--;   // decrease position
		}
		
		if(sum == num){
			System.out.println("Dissarium Number");
		}
		else {
			System.out.println("Not a Dissarium Number");
		}
	}
}