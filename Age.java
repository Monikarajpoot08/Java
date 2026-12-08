// This program calculates the age difference between two people.
import java.util.Scanner;

class Age {
    int age1, age2;

    void calculate() {
        if (age1 > age2)
            System.out.println("Age Difference: " + (age1 - age2));
        else
            System.out.println("Age Difference: " + (age2 - age1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Age a = new Age();

        System.out.println("Enter first person's age:");
        a.age1 = sc.nextInt();

        System.out.println("Enter second person's age:");
        a.age2 = sc.nextInt();

        a.calculate();
    }
}