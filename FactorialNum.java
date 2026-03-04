import java.util.Scanner;
class FactorialNum 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		//enter a num you want to factor
		System.out.println("Enter a num:");
		int num = sc.nextInt();
		int fact = 1;
		for(int i = num ; i>0;i--){
			fact *=i;;
		}
		System.out.println(fact);
	}
}
