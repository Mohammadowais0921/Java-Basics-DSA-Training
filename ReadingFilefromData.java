import java.io.File;
import java.util.Scanner;

public class ReadingFilefromData {
public static void main(String[] args) {
    try{
         File file=new File("demo.txt");
        Scanner reader=new Scanner(file);
        while(reader.hasNextLine()){
            String line=reader.nextLine();
            System.out.println(line);
        }
    }
//     catch(){
        
//     }
// }
    
}}