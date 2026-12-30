import java.util.Scanner;

public class checkPrime {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your number: ");
        int a = input.nextInt();

        if (isPrime(a))
            System.out.println(a + " is prime");
        else
            System.out.println(a + " is not prime");

        input.close();
    }

    public static boolean isPrime(int a) {
        if (a <= 1)
            return false;

        if (a == 2)
            return true;

        int i = a / 2;

        while (i >= 2) {
            if (a % i == 0)
                return false;
            i--;
        }

        return true;
    }
}