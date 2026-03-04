import java.util.Scanner;
class CharOrNot
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		//user input 
		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);
		
		//output
		String output = 
			((ch>='A' && ch<='Z' || ch>='a' && ch <= 'z'))?
			((ch>='A'&& ch<='Z')?(ch+" it's An UPPERCASE"):(ch+" it's An LOWERCASE")):
			(ch+" it's Not an Aplhabet");
		System.out.println(output);
	}
}
