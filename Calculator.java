import java.util.Scanner; 
class Calculator 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		for (; ; )
			
		{
			
			System.out.println("\n *******WELCOME TO CALCULATOR******* \n");
			//operand 1 
			System.out.println("Enter operand 1 : ");
			double operand1 = sc.nextDouble();
			
			//operator
			System.out.println("Enter Operator: ");
			double operator = sc.next().charAt(0);
			
			//operand 2 
			System.out.println("Enter operand 2 : ");
			double operand2 = sc.nextDouble();
			
			double output = 0;
			 output = (operator == '+')?
							(operand1+operand2):
							((operator == '-')?
							(operand1 - operand2):
							((operator == '*')?
							(operand1 * operand2):
							((operator == '/')?
							(operand1/operand2):
							((operator=='%')?
							(operand1%operand2):
							(Double.MAX_VALUE)))));
			
			System.out.println();
			
			if(output==Double.MAX_VALUE) {
				System.out.println("\n INVALID OPERATOR  \n");
			}
			else {
				System.out.println(operand1+ " "+operator+ " "+operand2+" = " +String.format("%.3f",output));
			
		}
		
	}
}
}
