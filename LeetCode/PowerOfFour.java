
import java.util.Scanner;

public class PowerOfFour {

    public static boolean isPowerOfFour(int n) {

        if (n < 4) {
            if (n == 1) {
                return true;
            }
            return false;
        }

        if (n % 4 != 0) {
            return false;
        } else {
            return isPowerOfFour(n / 4);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        boolean result = isPowerOfFour(n);

        System.out.println(result);

        sc.close();
    }
}
