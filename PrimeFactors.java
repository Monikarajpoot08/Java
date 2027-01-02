// program to print the prime factors of the number
import java.util.Scanner;
class PrimeFactors {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        System.out.println("enter a number:  ");
        int num = sc.nextInt();
        for (int i = 2; i <= num; i++) {

            while (num % i == 0) {
                System.out.println(i);
                num = num / i; 
            }
        }
    }
}