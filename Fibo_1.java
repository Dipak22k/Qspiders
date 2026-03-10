import java.util.Scanner;

class Fibo_1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.print("Enter a start: ");
		int str = sc.nextInt();
		
		System.out.print("Enter a end: ");
		int end = sc.nextInt();
		
		int n1 = 0;
		int	n2=1;
		int ans;
		int count = 0;
		
		for (int i = str;i<=end ;i++ )
		{
			if(n1>=str && n1<=end){
				
				System.out.print(n1+" ");
				count++;
			}
			ans = n1+n2;
			n1 = n2;
			n2 = ans;
			
		}
		System.out.print("\nCount of Fibo Series is : "+count);
		
		
	}
}
