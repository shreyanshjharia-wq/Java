import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int t = sc.nextInt();

        int answer = num + 2 * t;

        System.out.println(answer);

        sc.close();
    }
}
