import java.util.Scanner;

class Factorial1 {

    int fact(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * fact(n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        Factorial1 f = new Factorial1();

        int result = f.fact(n);

        System.out.println("Factorial: " + result);
    }
}