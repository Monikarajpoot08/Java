class Frequency {
    public static void main(String[] args) {

        int a[] = {99,66,66,88,10, 20, 10, 40};

        boolean visited[] = new boolean[a.length];

        for (int i = 0; i < a.length; i++) {

            if (visited[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < a.length; j++) {

                if (a[i] == a[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(a[i] + " = " + count + " times");
        }
    }
}
