import java.util.Scanner;
class SwitchExample  
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("1.ADD\n2.SQUARE\n");
		System.out.println("Enter your resp:");
		String resp = sc.next().toUpperCase();
		switch(resp){
			case "ADD" :{
				System.out.println("Enter your num1:");
				int num1 = sc.nextInt();
				System.out.println("Enter your num2:");
				int num2 = sc.nextInt();
				int sum = num1 + num2;
				System.out.print("Addition is :"+sum);
				break;
				
			}
			case "SQUARE" :{
				System.out.println("Enter your num:");
				int num = sc.nextInt();
				int sqr = num* num;
				System.out.println("Square is "+sqr);
				break;
				
			} 
			default:{
				System.out.println("Invalid Response");
			
			}
		}
}
}
