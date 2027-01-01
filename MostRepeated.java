// if multiple characters have the same highest frequency, it prints the first one encountered.
class MostRepeated {
    public static void main(String[] args) {
        String str = "help me monika mam";

        int max = 0;
        char result = ' ';

        for (int i = 0; i < str.length(); i++) {

            int count = 0;

            for (int j = 0; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (count > max) {
                max = count;
                result = str.charAt(i);
            }
        }

        System.out.println("Most repeated character: " + result);
        System.out.println("Frequency: " + max);
    }
}