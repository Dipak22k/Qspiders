import java.util.Scanner;
class DigitOrNot 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		//user input for DIGIT checking
		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);
		
		String output = 
			//UPPERCASE	
		(ch>=48 && ch<=57)?
			(ch+" it is a DIGIT"):
			(ch+" Not a DIGIT");
		System.out.print(output);
	}
}
