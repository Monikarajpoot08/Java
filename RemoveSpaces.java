class RemoveSpaces {
    public static void main(String[] args) {

        String str = "this university is very good";

        String result = "";

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) != ' ') {
                result = result + str.charAt(i);
            }
        }

        System.out.println(result);
    }
}