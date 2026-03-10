import java.util.Scanner;
class Amstrong1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number:" );
		int num = sc.nextInt();
		int sum = 0;
		int original = num;
		for(int i = num ; i!=0 ; i/=10){
			int LDigit = i %10;
			sum+=(LDigit*LDigit*LDigit);
			
		}
		if(sum == original){
			System.out.println("Amstrong num: "+sum);
		}
		else{
			System.out.println("not an Amstrong num: "+sum);	
		}
		
	}
}
