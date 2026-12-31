// swap the first and last characters of a string
class SwapCharacters {
    public static void main(String[] args) {

        String str = "switzerland";

        char first = str.charAt(0);
        char last = str.charAt(str.length() - 1);

        String result = last + str.substring(1, str.length() - 1) + first;

        System.out.println(result);
    }
}