import java.util.Scanner;
class MAR_20_PATTERN1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		int n = 15;
		
		for (int i = 0 ;i<n ;i++ )
		{
			for (int j = 0;j<n ;j++ )
			{
				if (i==0||j==0|| i == j || i ==0 && j<n || j==0 && i<n || (i == n -1) && j < (3* n/4) || j == n-1 && i <(3*n/4)  )
				{
					System.out.print("*"+" ");
				}
				else {
					System.out.print(" "+" ");
				}
				
			}
			System.out.println();
		}
		
	}
}
