import java.util.Scanner;
class IfElse2
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter Your Username:");
		String user = sc.nextLine();
		
		System.out.println("Enter Your Password:");
		String pass = sc.nextLine();
		
		
		if(user.equals("admin") && pass.equals("1234")){
			System.out.println("Login Sucesssful!");
			}
		else	{
			System.out.println("Invalid username or Password");
		}
}
}
