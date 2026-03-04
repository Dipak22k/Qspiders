import java.util.Scanner;
class  LoopExample
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a num:");
		for(int i = 1 ,num = sc.nextInt(); i<=10;i++){
			System.out.println(num+" X "+i+" = "+ (num*i));
			
		}
	}
}
