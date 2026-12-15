// reverse each word in a string
class ReverseWords {
    public static void main(String[] args) {

        String str = "learn programming language";

        String words[] = str.split(" ");

        for (int i = 0; i < words.length; i++) {

            String rev = "";

            for (int j = words[i].length() - 1; j >= 0; j--) {
                rev = rev + words[i].charAt(j);
            }

            System.out.print(rev + " ");
        }
    }
}
