import java.util.Scanner;
class ForLoopExp1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		System.out.println("Enter a num: ");
		int num = sc.nextInt();
		for(int i = num ; i>0 ; i/=10){
			num = i%10;
			sum+=num;
			System.out.println(sum+" ");
		}
	}
}
