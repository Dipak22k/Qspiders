class CharacterOrNot 
{
	public static void main(String[] args) 
	{
		System.out.print("Enter a character : ");
		char ch = new java.util.Scanner(System.in).next().charAt(0);
		
		String output = 
			(ch>='A' && ch <= 'Z' || ch>='a' && ch <= 'z')?
			((ch>='A' && ch <='Z')?
			(ch+ " it is an UPPERCASE ALPHABET" ):
			(ch+" it is an LOWERCASE ALPHABET")):
			((ch>=48 && ch<=57)?(ch+ " it is DIGIT"): (ch+ " it is a SPECIAL CHARACTER"));
		System.out.println(output);
	}
}
