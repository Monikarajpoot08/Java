// program to count the characters in the file
import java.io.*;
class MyFile {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("student.txt");

            int count = 0;
            int i;

            while ((i = fr.read()) != -1) {
                count++;
            }

            fr.close();

            System.out.println("Total characters: " + count);
        }
        catch (IOException e) {
            System.out.println(e);
        }
    }
}
