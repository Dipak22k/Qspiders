import java.util.Scanner;
class CharOrNot2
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
			((ch>=44 && ch<=57)?(ch+" it's an Digit"): (ch+ " it's An Special Character"));
		System.out.println(output);
	}
}
