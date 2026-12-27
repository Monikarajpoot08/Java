// program to remove duplicate characters from a string
// and print a string with unique characters only
class RemoveDuplicateCharacter {
    public static void main(String[] args) {

        String str = "Multitalented";

        for (int i = 0; i < str.length(); i++) {

            boolean found = false;

            for (int j = 0; j < i; j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    found = true;
                    break;
                }
            }

            if (found == false) {
                System.out.print(str.charAt(i));
            }
        }
    }
}