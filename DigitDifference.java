// difference between sum of even and odd digits of a number
class DigitDifference {
    public static void main(String[] args) {

        int n = 578946;
        int even = 0, odd = 0;

        while (n > 0) {
            int rem = n % 10;

            if (rem % 2 == 0) {
                even = even + rem;
            } else {
                odd = odd + rem;
            }

            n = n / 10;
        }

        int diff = even - odd;

        System.out.println("Sum of even digits: " + even);
        System.out.println("Sum of odd digits: " + odd);
        System.out.println("Difference: " + Math.abs(diff));
    }
}
