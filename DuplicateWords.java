// program to print duplicate words in a string
class DuplicateWords {
    public static void main(String[] args) {

        String str = "she is very talented she works in google google is a good company";

        String words[] = str.split(" ");

        for (int i = 0; i < words.length; i++) {

            for (int j = i + 1; j < words.length; j++) {

                if (words[i].equals(words[j])) {
                    System.out.println(words[i]);
                    break;
                }
            }
        }
    }
}