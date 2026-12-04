// 561 = 5*6*1 = 30
import java.util.Scanner;
class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number:");
        int n = sc.nextInt();

        int product = 1;

        while (n > 0) {
            product = product * (n % 10);
            n = n / 10;
        }

        System.out.println("Product: " + product);
    }
}