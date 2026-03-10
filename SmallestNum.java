import java.util.Scanner;
class SmallestNum 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a num: ");
		int num = sc.nextInt();
		
		int smallest = 9;
	for (int i = num;i!=0  ; i/=10)
	{
		int Ldigit = i%10;
		if(Ldigit<smallest){
			smallest = Ldigit;
			
		}
			
	}
		System.out.println("Smallest digit = " + smallest);
	}
}
