// simple class-object java program to calculate electricity bill
import java.util.Scanner;

class Electricity {
    int units;

    void calculate() {
        int bill = units * 5;
        System.out.println("Electricity Bill: " + bill);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Electricity e = new Electricity();

        System.out.println("Enter electricity units:");
        e.units = sc.nextInt();

        e.calculate();
    }
}