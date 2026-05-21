
package com.mycompany.qlsinhvien;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class QLSinhVien {

    public static void main(String[] args)  {
        SinhVien s1 = new SinhVien(10, "Anh");
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=QLHaiSan;encrypt=true;trustServerCertificate=true","sa","thanglongK");
            String que = "select * from SinhVien";
            String insString = "INSERT INTO [dbo].[SinhVien]([id],[name]) VALUES (?,?)";
            PreparedStatement sta = conn.prepareStatement(que);
            PreparedStatement state = conn.prepareStatement(insString);
            state.setInt(1, s1.id);
            state.setString(2, s1.name);
            state.executeUpdate();
            int input;
            Scanner s = new Scanner(System.in);
            //System.out.print("Nhap ma sv:");
            //input = s.nextInt();
            //sta.setString(1, String.valueOf(input));
            ResultSet data = sta.executeQuery();
            if(data != null){
                try{
                    BufferedWriter writer = new BufferedWriter(new FileWriter("D:/sinhvien.txt"));   
                    while(data.next() != false){
                        int id = data.getInt("id");
                        String name = data.getString("name");
                        System.out.println("Id:" + id);
                        System.out.println("Name:" + name);
                        writer.write(id + " " + name);
                        writer.newLine();                       
                    }
                    writer.close();
                }
                    catch(IOException e){
                        e.printStackTrace();                     
                    }
                }
            conn.close();
            }  
           
        catch(Exception e){
            e.printStackTrace();
        } 
    }
}


class SinhVien{
    private static final long serialVersionUID = 1L; // Đề xuất khai báo serialVersionUID
    public int id;
    public String name;

    public SinhVien(int i, String n) {
        this.id = i;
        this.name = n;
    }  
}