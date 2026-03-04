import java.util.Scanner;
class SpecialOrNot
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		//user input 
		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);
		
		//output
		String output = 
			!((ch>='A' && ch <= 'Z') || (ch>= 'a' && ch <= 'z')|| (ch>='0' && ch>='9'))?
			(ch+" it's Not SPECIAL CHARACTER"):
			(ch+" it's an SPECIAL CHARACTER");
		System.out.println(output);
	}
}
