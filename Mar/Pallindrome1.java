import java.util.Scanner;

class RangeOfPallindrome1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start: ");
        int start = sc.nextInt();

        System.out.print("Enter end: ");
        int end = sc.nextInt();
		int n 
        for (int i = start; i <= end; i++) {

            int num = i;
            int reverse = 0;

            while (num > 0) {
                int last = num % 10;
                reverse = reverse * 10 + last;
                num = num / 10;
            }

            if (reverse == i) {
                System.out.println(i);
            }
        }
    }
}