
package com.mycompany.testmysql;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.DriverManager;
public class TestMysql {

    public static void main(String[] args) {
        try{            
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlhaisan","root","");
            
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
