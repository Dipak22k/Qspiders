import java.util.Scanner;
class vowel
{
	public static void main(String[] args) 
	{
		
		System.out.println("Enter your Character: ");
		Scanner ch = new Scanner(System.in).next().toUpperCase().charAt(0);
		
		String op = 
			(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O'|| ch == 'U') ?
			(ch + " it is a vowel")
			:(ch + " is not a vwoel");
		
		System.out.println(op);
			
	}
}
