import java.util.Scanner;
class CurrCon 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		for(; ; ){
			
			System.out.println("\n***********WELCOME*************\n");
			System.out.println("\n*************TO***********\n");
			System.out.println("\n****CURRENCY CONVERTER*******\n");
			
			System.out.println("1.USD");
			System.out.println("2.EUR");
			System.out.println("3.CAD");
			System.out.println("4.AUD");
			System.out.println("5.BDT");
			System.out.println("6.BTC"); //currency
			System.out.println("7.GBP");
			System.out.println("8.KWD");
			System.out.println("9.ZAR");
			System.out.println("10.ZWG");
			
			System.out.print("Enter a Currency:"); //currency to uppercase when user enter
			String curr = sc.next().toUpperCase();
			
			System.out.print("Enter a Amount:"); //user amt to convert
			double amt = sc.nextDouble();
			
			double CurrConv = 0; // def conversion 0 
			
			 
				if(curr.equals("USD")){
					CurrConv = amt/90.76;
				}			
				else if(curr.equals("EUR")){
					CurrConv = amt/107.46;
				}
				else if(curr.equals("CAD")){
					CurrConv = amt/66.53;
				}
				else if(curr.equals("AUD")){
					CurrConv = amt/64.13;
				}
				else if(curr.equals("BDT")){
					CurrConv = amt/0.74;
				}
				else if(curr.equals("BTC")){
					CurrConv = amt/63058797.8;
				}
				else if(curr.equals("GBP")){
					CurrConv = amt/123.51;
				}
				else if(curr.equals("KWD")){
					CurrConv = amt/296.07;
				}
				else if(curr.equals("ZAR")){
					CurrConv = amt/5.66;
				}
				else if(curr.equals("ZWG")){
					CurrConv = amt/3.54;
				}
				else {
					System.out.print("Invalid Currency Converter");
					continue;
				}
			System.out.printf("%n%.2f INR = %.2f %s %n",amt,CurrConv,curr);
		}
	}
}
