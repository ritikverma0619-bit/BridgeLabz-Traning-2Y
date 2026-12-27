import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        long reverse = 0;
        long temp = Math.abs(n);

        while (temp > 0) {

            long digit = temp % 10;

            reverse = reverse * 10 + digit;

            temp = temp / 10;
        }

        if (n < 0) {
            reverse = -reverse;
        }

        System.out.println(reverse);

        sc.close();
    }
}