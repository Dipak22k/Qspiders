import java.util.Scanner;
class MAR_10_LCM 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a n1 : ");
		int n1 = sc.nextInt();
		
		System.out.print("Enter a n2 : ");
		int n2 = sc.nextInt();
		
		
		int largest = n1>n2?n1:n2;
		int i = 1;
		while (true)
		{
			if((largest*i)%n1 == 0 && (largest*i)%n2 == 0 ){
				System.out.print("LCM: "+(largest*i));
				break;
			}
			i++;
		}
		
		
	}
}