import java.util.Scanner;
class NeonNum 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a num: ");
		int num = sc.nextInt();
		int sqr = num*num, sum = 0;
		while(sqr!=0){
			
			
			sum+=(sqr%10);
			sqr/=10;
			
		}
		
		if(sum == num){
			System.out.println("It's a neon num");
		}
		else{
			System.out.println("not a neon num");
		}
	}
}
