import java.util.Scanner;
import java.util.Scanner;
class NthPalindrome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int count = 0;
        int num = 1;

        while (true) {

            int temp = num;
            int reverse = 0;

            // reverse logic
            while (temp > 0) {
                int last = temp % 10;
                reverse = reverse * 10 + last;
                temp /= 10;
            }

            // check palindrome
            if (reverse == num) {
                count++;
            }

            // check position
            if (count == n) {
                System.out.println("Nth palindrome = " + num);
                break;
            }

            num++;
        }
    }
}