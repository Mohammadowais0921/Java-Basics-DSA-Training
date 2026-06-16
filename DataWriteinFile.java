import java.io.*;
import java.util.Scanner;

public class DataWriteinFile {

    public static void main(String[] args) {
        try {
            // Scanner sc = new Scanner(System.in);
            // System.out.println("Enter data into file:!!");
            // String data = sc.nextLine();
            File file = new File("demo.txt");
            FileWriter writer = new FileWriter(file,true);
            writer.write("Hi welcome to bits");
            writer.write("5c4");
            // writer.write(data);
            // writer.write(data);
            // writer.write(data);
            writer.close();
            System.out.println("Data written into the file");
        } catch (IOException e) {
            System.out.println("Issue while writing data into the file!!!");
        }

    }
}