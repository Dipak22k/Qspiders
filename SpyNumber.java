import java.util.Scanner;
class SpyNumber 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter a num: ");
		int num = sc.nextInt();
		int sum = 0;
		int product = 1;
		
		for(int i = num ; i!=0;i/=10){
			int lastD = i%10;
			sum+=lastD;
			product*=lastD;
		}
		if(sum == product){
				System.out.println("It's a spy  number sum : "+sum+" product: "+product);
			}
			else{
		System.out.println("It's not a spy  number"+sum+" "+product);
			}
	}
}
