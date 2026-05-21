package com.mycompany.mavenproject1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;
public class Mavenproject1 {

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3308/qlHaiSan", "root", "");
            String sql = "select * from haisan";
            Statement state = con.createStatement();
            ResultSet rs = state.executeQuery(sql);
            while(rs.next()){
                System.out.println("Ma:" + rs.getInt("ma") + " Ten:" + rs.getString("Ten") + " Gia:" + rs.getInt("gia") + " Dia chi:" + rs.getString("diachi"));
                con.close();
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
