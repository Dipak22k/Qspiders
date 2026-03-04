import java.util.Scanner;
class Scan  
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
	//Ask the user to enter their age and print whether they are eligible to vote (age = 18).
		
	//	System.out.println("Enter you age: ");
	//	int a = sc.nextInt();
	//	String age = a >=18 && a < 100 ? "you'are Eligible to Vote: "+a:"Minor";
	//	System.out.println(age);
	
	//Ask the user to enter a number and print whether it is positive, negative, or zero.
	
	//	System.out.println("Enter a Number: ");
	//	int number = sc.nextInt();
	//	String num = number > 0 ? "Positive":
	//				number<0?"Negative":
	//				number==0?"Zero": "Invalid Input";
	//	System.out.println(num);
	
	//Ask the user to enter two integers and print the larger number.
	
	//	System.out.println("Enter a Number 1: ");
	//	int n1 = sc.nextInt();
	//	System.out.println("Enter a Number 2: ");
	//	int n2 = sc.nextInt();	
	//	int largest = n1 > n2 ? n1 : n2;
	//	System.out.println(largest);
	
	//Ask the user to enter a character and check whether it is a vowel or consonant.

//	System.out.println("Enter a Character: ");
//	char ch = sc.next().charAt(0);
//	String vowel = (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')? "Vowel" : "Not Vowel"; 
//	System.out.println(vowel);


//Ask the user to enter a number and check whether it is even or odd.

//	System.out.println("Enter a number: ");
//	int n1 = sc.nextInt();
//	String evenOdd = n1%2==0?"even":"odd";
//	System.out.println(evenOdd);

//Ask the user to enter a number and print the sum of digits

  System.out.println("Enter num: ");
  int n1 = sc.nextInt();
  int n2 = sc.nextInt();
  int n3 = sc.nextInt();
  int n4 = sc.nextInt();
  
  int sum = n1 + n2+ n3+n4;
  System.out.println("Sum : "+sum);
	}
}
