import java.util.Scanner;
class StonePaperScissors
{	
		
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int userCount = 0 , botCount = 0;
		for(; ; ){
			
			System.out.println("\n  ******WELCOME****** \n");
			System.out.println("  STONE PAPER SCISSORS \n");
			System.out.println("1.STONE \n2.PAPER \n3.SCISSORS");
			
			System.out.print("Enter you choice: ");
			int userChoice = sc.nextInt();
			
			//user input
			String user = "";
			if(userChoice < 1 ||  userChoice >3){
			System.out.println("\n  INVALID CHOICE \n");
			continue ;
			}
			else if (userChoice == 1)
			{
				user = "STONE";
			}
			else if (userChoice == 2)
			{
				user = "PAPER";
			}
			else 
			{
				user = "SCISSOR";
			}
			userCount++;
			
			
		
			
			//bot input
			int  botChoice = 0;
			for(int i=1;i<=100;i++){
				 botChoice = (int)(Math.random()*10);
				if(botChoice >=1  || botChoice <=3){
					break;
				}
			}
			
			
			String bot = "";
			if(botChoice == 1)
				bot = "STONE";	
			else if(botChoice == 2)
				bot = "PAPER";
			else 
				bot = "SCISSOR";
			
			botCount++;
			
			
			System.out.println("\n        USER     BOT        ");
			System.out.println("\n        "+user+" "+bot+"    ");
			System.out.println("\n        user:"+userCount+" "+"bot:"+botCount+"    ");
			
			
			//game logic 
			
			if(user.equals("PAPER") && bot.equals("STONE") || user.equals("SCISSOR") && bot.equals("PAPER") || user.equals("STONE") && bot.equals("SCISSOR")) {
				System.out.println("\n       ***USER WON***  \n ");
			}
			else if(user.equals("STONE") && bot.equals("PAPER") || user.equals("PAPER") && bot.equals("SCISSOR") || user.equals("SCISSOR") && bot.equals("STONE")) {
				System.out.println("\n      ***BOT WON***  \n ");
			}
			else {
					System.out.println("\n ****IT'S A DRAW******* \n");
			}
			
			
			
			
			
			
			
			
		}
	}
}
