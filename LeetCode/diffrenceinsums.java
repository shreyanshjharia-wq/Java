
import java.util.Scanner;

public class diffrenceinsums {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter m: ");
        int m = sc.nextInt();

        int x = 0;
        int y = 0;

        for (int i = 1; i <= n; i++) {

            if (i % m == 0)
                x = x + i;
            else
                y = y + i;
        }

        System.out.println("Answer: " + (y - x));

        
    }
}
