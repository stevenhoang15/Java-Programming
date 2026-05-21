
package com.mycompany.testsql;

import java.io.FileOutputStream;
import java.io.IOException;

public class TestSql {
    public static void main(String[] args) {
        try{
            FileOutputStream out = new FileOutputStream("D:/sinhvien.txt");
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
