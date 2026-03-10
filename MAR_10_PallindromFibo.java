import java.util.Scanner;

class MAR_10_PallindromFibo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int reverse = 0;
        int n1 = 0 , n2 = 1 , ans = 0;

        System.out.print("Enter a palindrome digit: ");
        int num = sc.nextInt();

        System.out.print("Enter a start digit: ");
        int str = sc.nextInt();

        System.out.print("Enter a end digit: ");
        int end = sc.nextInt();

        // Reverse number
        for(int i = num; i > 0 ; i /= 10)
        {
            int Ldigit = i % 10;
            reverse = reverse * 10 + Ldigit;
        }

        if(num == reverse)
        {
            System.out.println("Palindrome number");

            for(int i = str ; i <= end ; i++)
            {
                if(n1 >= str && n1 <= end)
                {
                    if(n1 == num)
                    {
                        System.out.println("Fibo Palindrome");
                        return;
                    }
                }

                ans = n1 + n2;
                n1 = n2;
                n2 = ans;
            }

            System.out.println("Palindrome but not Fibonacci");
        }
        else
        {
            System.out.println("Not Palindrome");
        }
    }
}