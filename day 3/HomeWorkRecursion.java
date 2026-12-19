
import java.util.Scanner;

class HomeWorkRecursion {

    // 1. Print numbers from 1 to N
    static void printNumbers(int n) {

        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }

        System.out.println();
    }

    // 2. Sum of digits
    static int sumDigits(int n) {

        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum = sum + digit;
            n = n / 10;
        }

        return sum;
    }

    // 3. Count digits
    static int countDigits(int n) {

        int count = 0;

        if (n == 0) {
            return 1;
        }

        while (n > 0) {
            count++;
            n = n / 10;
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        // Print numbers
        System.out.print("Numbers: ");
        printNumbers(n);

        // Sum of digits
        System.out.println("Sum of digits: " + sumDigits(Math.abs(n)));

        // Count digits
        System.out.println("Count of digits: " + countDigits(Math.abs(n)));

        sc.close();
    }
}
