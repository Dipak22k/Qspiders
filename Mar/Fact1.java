import java.util.Scanner;

class RangeOfFact1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start: ");
        int start = sc.nextInt();

        System.out.print("Enter end: ");
        int end = sc.nextInt();
		int count= 0 ;

        for (int j = start; j <= end; j++) {
            int fact = 1;
			

            for (int i = 1; i <= j; i++) {
                fact *= i;
				
            }
			count++;
            System.out.println(j + "! = " + fact);
            
        }
		System.out.println("Count is : "+count);
    }
}