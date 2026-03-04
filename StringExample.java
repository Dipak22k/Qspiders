import java.util.Scanner;
class StringExample 
{
	public static void main(String[] args) 
	throws InterruptedException
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a String: ");
		String str = sc.nextLine();
		System.out.println();
		for (int i = 0 ;i<str.length() ;i++ )
			
		{
			char ch = str.charAt(i);
			System.out.println(ch);
			Thread.sleep(500);
		}
		System.out.println();
	}
}
