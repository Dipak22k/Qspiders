import java.util.Scanner;
class  SwitchExpression
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner (System.in);
		System.out.print("1.ADD\n2.SQUARE\n");
		System.out.print("Enter your response:");
		String resp = sc.next().toUpperCase();
		String output = switch(resp){
			
			case "ADD" -> {
				System.out.print("Enter a num1:\n");
				int num1 = sc.nextInt();
				System.out.print("Enter a num2:\n");
				int num2 = sc.nextInt();
				yield num1+num2;
				break;
			}
			default ->{
				System.out.println("Invalid Response");
			}
		};
		System.out.println("The Output is :"+output);
	}
}
