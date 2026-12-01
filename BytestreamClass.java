// writing multiple texts to a file using FileOutputStream
import java.io.*;
class BytestreamClass {
    public static void main(String[] args) {
        try {
            FileOutputStream fout =
                new FileOutputStream("Multiple_Texts.txt");

            String s = "Hello, greetings of the day. \n";
            String s1 = "i am doing great \n";
            String s2 = "Learning Java Programming";

            fout.write(s.getBytes());
            fout.write(s1.getBytes());
            fout.write(s2.getBytes());

            fout.close();

            System.out.println("Data written successfully");
        }
        catch (IOException e) {
            System.out.println("Error occurred");
        }
    }
}