import java.util.Scanner;
class MAR_10_CO_PRIME
{
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter num 1: ");
        int n1 = sc.nextInt();

        System.out.print("Enter num 2: ");
        int n2 = sc.nextInt();

        int smallest = n1 < n2 ? n1 : n2;

        while(true)
        {
            if(n1 % smallest == 0 && n2 % smallest == 0)
            {
                System.out.println("HCF: " + smallest);
                break;
            }
            smallest--;
        }
		if(smallest == 1){
			System.out.print("Co-prime Number");
		}
		else{
			System.out.println("Not a co-prime number");
		}
		
	}
}
