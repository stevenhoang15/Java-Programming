
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class fileIO {
    public static void main(String[] args){
        List<String> content = new ArrayList<>();
        Scanner s = new Scanner(System.in);
        String filePath = "D:/JavaPrograming/JavaTLU/Business/Demo.txt";
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))){
            System.out.print("Nhap chuoi:");
            String line = s.nextLine();
            content.add(line);
            writer.write(line);
            writer.newLine();
            s.close();
        }
        catch(IOException e){
            e.printStackTrace();          
        }
    }
}
