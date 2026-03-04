import java.util.Scanner;
class PinValidate 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int attempt = 0;
		final int originalPin = 5678;
		
		do{
			System.out.println("Enter your pin: ");
			int pin = sc.nextInt();
			
			if(pin == originalPin){
				System.out.println("! Phone Unlocked ! ");
				break;
			}
			else {
				attempt++;
				System.out.println("Incorrect Pin! , Attempts Left:"+(3-attempt));
			}
		}	while(attempt<3);
		if(attempt==3){
			System.out.println("Phone Locked ! Maximum Limits Reached , Try Again After 24 Hours");
		}
		
	}
}
