// calculate shopping bill
import java.util.Scanner;

class Shopping {
    int price, quantity;
    double total, discount, finalBill;

    void calculate() {
        total = price * quantity;

        if (total >= 5000)
            discount = total * 0.20;
        else if (total >= 3000)
            discount = total * 0.10;
        else
            discount = 0;

        finalBill = total - discount;

        System.out.println("Total Amount: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Bill: " + finalBill);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Shopping s = new Shopping();

        System.out.println("Enter product price:");
        s.price = sc.nextInt();

        System.out.println("Enter quantity:");
        s.quantity = sc.nextInt();

        s.calculate();
    }
}