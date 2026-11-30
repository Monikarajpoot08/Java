// Program to delete a file  
import java.io.*;
class DeleteFile {
    public static void main(String[] args) {
        File f = new File("student.txt");

        if (f.delete()) {
            System.out.println("File deleted successfully");
        }
        else {
            System.out.println("File not found");
        }
    }
}
