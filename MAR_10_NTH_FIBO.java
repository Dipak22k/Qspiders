import java.util.Scanner;
class MAR_10_NTH_FIBO 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int n1 = 0 , n2 = 1 ,ans;
		System.out.print("Enter the Nth Fibo number: ");
		int n = sc.nextInt();
		
		for (int i =1 ;i<=n ;i++ )
			
		{
			if(n1<=n){
				ans = n1+n2;
			System.out.print(n1+" ");
			n1 = n2;
			n2 = ans;
			}
			
		}
	}
}
