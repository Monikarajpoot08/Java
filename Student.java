// grade calculator
import java.util.Scanner;

class Student {
    int marks;

    void calculate() {
        if (marks >= 90)
            System.out.println("Grade A");
        else if (marks >= 75)
            System.out.println("Grade B");
        else if (marks >= 60)
            System.out.println("Grade C");
        else if (marks >= 40)
            System.out.println("Grade D");
        else
            System.out.println("Fail");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        System.out.println("Enter marks:");
        s.marks = sc.nextInt();

        s.calculate();
    }
}