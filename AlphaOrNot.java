import java.util.Scanner;
class AlphaOrNot
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		//user input 
		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);
		
		//output
		String output = 
			((ch>='A' && ch <= 'Z') || (ch>= 'a' && ch <= 'z'))?
			(ch+" it's an ALPHABET"):
			(ch+" it's Not an Alphabet");
		System.out.println(output);
	}
}
