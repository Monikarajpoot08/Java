// program to read no. of characters and words from a text file
import java.io.*;
class ReadCharacters {
    public static void main(String[] args) throws IOException {

        FileReader fr = new FileReader("source.txt");
        BufferedReader br = new BufferedReader(fr);

        int characters = 0;
        int words = 0;
        String line;

        while ((line = br.readLine()) != null) {

            characters += line.length();

            String arr[] = line.split("\\s+");

            if (!line.trim().isEmpty()) {
                words += arr.length;
            }
        }

        System.out.println("Total Characters: " + characters);
        System.out.println("Total Words: " + words);

        br.close();
        fr.close();
    }
}