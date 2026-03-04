import java.util.Scanner;
class vowel
{
	public static void main(String[] args) 
	{
		
		System.out.println("Enter your Character: ");
		char ch = new Scanner(System.in).next().toUpperCase().charAt(0);
		
		String op = 
			(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O'|| ch == 'U') ?
			(ch + " it is a vowel")
			:(ch + " is  consonents");
		
		System.out.println(op);
			
	}
}
javap java.lang.string