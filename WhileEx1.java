import java.util.Scanner;
class WhileEx1 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		
		System.out.print("Enter start Year:");
		int str = sc.nextInt();
		
		System.out.print("Enter end Year:");
		int end = sc.nextInt();
		
		int cnt = 0;
		int i = str ;
		while (i<=end)
		{
			
			if(i%400 == 0 || i% 4 == 0 && i%100 != 0){
				System.out.println("leap  : "+i+" ");
				cnt++;
				
			}
			i++;
			
			
			
		}
		System.out.println("count: "+cnt);
		
			
	}
}
