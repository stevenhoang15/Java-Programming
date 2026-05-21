
package com.mycompany.testobjectfile;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
public class TestObjectFile {

    public static void main(String[] args) {
        
        try{
            HocVien h = new HocVien(1, "Kha", "Hai Duong");
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=QLHaiSan;encrypt=true;trustServerCertificate=true","sa","thanglongK");
            String que = "select * from HocVien";
            PreparedStatement sta = conn.prepareStatement(que);
            //sta.setInt(1, h.getId());
            //sta.setString(2, h.getName());
            //sta.setNString(3, h.getAdd());
            ResultSet data = sta.executeQuery();
            while(data.next() != false){
                try{
                    FileOutputStream out = new FileOutputStream("D:/hocvien.txt");
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(out);
                    HocVien h1 = new HocVien(data.getInt("id"), data.getString("name"), data.getString("address"));
                    objectOutputStream.writeObject(h1);
                    out.close();
                    objectOutputStream.close();
                    
                    FileInputStream in = new FileInputStream("D:/hocvien.txt");
                    ObjectInputStream objectInputStream = new ObjectInputStream(in);
                    HocVien h2 = (HocVien) objectInputStream.readObject();
                    System.out.println(h2.toString());
                    in.close();
                    objectInputStream.close();
                }
                catch(ObjectStreamException e){
                    e.printStackTrace();
                }
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

class HocVien implements Serializable{
     private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private String address;
    
    public int getId(){
        return id;
    }
    
    public String getName(){
        return name;
    }
    
    public String getAdd(){
        return address;
    }
    
    public HocVien(int i, String n, String a){
        this.id = i;
        this.name = n;
        this.address = a;
    }
    
    @Override
    public String toString(){
        return "ID: " + id + " Name: " + name + " Address: " + address;
    }
}