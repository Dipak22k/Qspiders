import java.util.Scanner;
class OneToN 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int cnt = 0;
		System.out.println("Enter N number: ");
		int n = sc.nextInt();
		
		for(int i = 0 ; i<=n ; i++){
			if(i%5==0){
				System.out.println("The Number is Divisible by: "+i);
				cnt++;
			}
			
		}
		System.out.println("Count: "+cnt);
	}
}
