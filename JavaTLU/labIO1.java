
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class labIO1 {
    public static void main(String [] args){
        Scanner s = new Scanner(System.in);
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("D:/Tony.txt"))){
            for(int i = 0; i < 5; i++){
                System.out.print("Nhap chuoi:");
                String str = s.nextLine();
                writer.write(str);
                writer.newLine();
            }
            writer.flush();
            writer.close();
        }
        catch(IOException i){
            i.printStackTrace();
        }
        System.out.println("Noi dung file");
        List<String> listContent = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader("D:/Tony.txt"))){
            String line;
            while ((line = reader.readLine()) != null) {
                listContent.add(line);
                System.out.println("Line=" + line);
            }
        }catch(IOException e){
            e.printStackTrace();
        }

        System.out.println("Noi dung file dao nguoc");
        for(int i = 4; i >= 0; i--){
            System.out.println(listContent.get(i));
        }
        s.close();
    }
}
