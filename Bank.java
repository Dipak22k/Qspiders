import java.util.Scanner;
import java.util.ArrayList;
class Bank 
{
	static String name ; 
	static long contactNo;
	static int pin;
	static double balance;
	static ArrayList<String> transactions = new ArrayList<String>();
	public static void main(String[] args) 
		
	{
		bankSeva:
		for(; ; )
		{
			
			System.out.print("\n********** WELCOME ***********\n");
			System.out.print("\n********** TO ***********\n");
			System.out.print("\n********** LAXMI CHIT FUND ***********\n");
			System.out.print("1.Create Account\n");
			System.out.print("2.Login");
			System.out.print("\n Enter your Response : ");
			int  option1 = new Scanner(System.in).nextInt();
			
			switch(option1)
		{
				case 1 :{
					if(name!=null){
						System.out.println("**USER ALREADY EXISTS!**");
						continue;
					}
					System.out.print("\nCREATE YOUR ACCOUNT\n\n");
					//create account credentials
					System.out.print("Enter your Name:\n"); //name creadentials
					 name = new Scanner (System.in).nextLine();
					
					System.out.print("Enter your ContactNo: \n"); //contact number creadentials
					 contactNo = new Scanner (System.in).nextLong();
					
					System.out.print("Enter your pin: \n"); //user pin  creadentials
					 pin = new Scanner (System.in).nextInt();
					
					System.out.print("Enter your Deposit Amount: \n"); //Deposit Amount creadentials
					balance = new Scanner (System.in).nextDouble();
					
					transactions.add("Deposit:"+balance);
					
					System.out.print("\nYour Account Has Been Created Successfully!\n\n");
					break;
				}
				case 2:{
					if(name==null){
						System.out.println("Create your Account First");
						continue;
					
			}
				
				
				}
			}
					System.out.println("LOGIN MODULE");
					System.out.println("Enter your contact number: ");
					long userContact = new Scanner (System.in).nextLong();
					
					System.out.println("Enter the userpin: ");
					int userPin = new Scanner(System.in).nextInt();
					
					if(userContact==contactNo && userPin == pin){
						 System.out.println("Login Successful!");
						 for( ; ; ){
							System.out.print("1.Deposit:\n");
							System.out.print("2.Withdraw:\n");
							System.out.print("3.Check Balance :\n");
							System.out.print("4.Transactions :\n");
							System.out.print("5.Logout:\n");
							System.out.print("Enter Your Response :\n");
							int option2 = new Scanner(System.in).nextInt();
							
							switch(option2){
								
								case 1 : {
											System.out.print("**Deposit Module***\n");
											System.out.print("Deposit Amt:");
											double depositAmt = new Scanner(System.in).nextDouble();
											balance+=depositAmt;
											transactions.add("Despoit:"+balance);
											System.out.print("Debited Successfully! \n");
											break;
											
								}
								case 2 : {
											System.out.print(" Withdraw Module\n");
											
											System.out.println("Withdraw Amt:\n");
											int wtdAmt = new Scanner(System.in).nextInt();
											if(userPin == pin){
												if(wtdAmt<=balance){
															balance-=wtdAmt;
											transactions.add("Withdraw:"+wtdAmt);
												}else{
													System.out.println("INSUFFICIENT FUNDS\n");
												}
											
											}
												else{
												System.out.println("Invalid pin \n");
											}
											
											
											break;
								}
								case 3 : {
											System.out.print(" Check Balance \n");	
											System.out.println("Enter your pin:");
											int userPin2 = new Scanner(System.in).nextInt();
											if(userPin2 == pin ){
												System.out.println("Your Current Balance is: "+balance + "rs.\n");
											}
											else{
												System.out.print("Invalid Pin.\n");
												
											}
											break;
								}
								case 4 : {
											System.out.print(" Transactions \n");
											for (String ele : transactions )
											{
												System.out.println(ele);
											}
											System.out.print("Your ACC Balamce: \n" +balance);
											break;
								}
								case 5 : {
											System.out.print(" Logout\n");
											System.out.println("THANK YOU AND VISIT AGAIN");
											continue bankSeva;
								}
											default :{
												System.out.print("Invalid Response....\n");
												break;
											}
								
							}
						 }
						
					}
					
					
				}
			}
		}
	

