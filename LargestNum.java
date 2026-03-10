import java.util.Scanner;
class LargestNum 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int Largest = 1	;
		
		System.out.println("Enter a num: ");
		int num = sc.nextInt();
		for (int i = num;i>0 ;i/=10 )
		{
			int Ldigit = i%10;
			if(Ldigit>Largest){
				Largest = Ldigit;
			
		}
			
		
		
	}
	System.out.println("Largest:"+Largest);
}
}
