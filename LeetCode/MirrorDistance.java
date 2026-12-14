
import java.util.Scanner;

public class MirrorDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int r = 0;

        while (n > 0) {
            int l = n % 10;
            r = (r * 10) + l;
            n = n / 10;
        }

        int ans = r - original;

        if (ans < 0) {
            ans = -ans;
        }

        System.out.println("Mirror Distance: " + ans);

        sc.close();
    }
}
