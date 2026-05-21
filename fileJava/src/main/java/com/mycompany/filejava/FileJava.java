
package com.mycompany.filejava;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileJava {

    public static void main(String[] args) {
        try{
           
            BufferedWriter writer = new BufferedWriter( new FileWriter("D:/sinhvien.txt"));
            writer.write("Hoang Tuan Kha");
            writer.newLine();
            writer.write("Hoang Tuan Kiet");
            writer.close();
            
            BufferedReader reader = new BufferedReader(new FileReader("D:/sinhvien.txt"));
            String line;
            List<String> lst = new ArrayList<String>();
            while((line = reader.readLine()) != null){
                lst.add(line);
                System.out.println(line);
            }
            for(int i = lst.size() - 1; i >= 0; i--){
                System.out.println(lst.get(i));
            }
            reader.close();
            
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
