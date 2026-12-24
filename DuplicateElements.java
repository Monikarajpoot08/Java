// program to print duplicate elements of an array
class DuplicateElements {
    public static void main(String[] args) {

        int a[] = {34,55,34,58,55,70,80,70,90,100};

        System.out.println("Duplicate elements:");

        for (int i = 0; i < a.length; i++) {

            for (int j = i + 1; j < a.length; j++) {

                if (a[i] == a[j]) {
                    System.out.println(a[i]);
                    break;
                }
            }
        }
    }
}
