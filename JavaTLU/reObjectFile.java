
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class reObjectFile {
    public static void main (String [] args){
        try{
            FileOutputStream out = new FileOutputStream("D:/hocvien.txt");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(out);
            HocVien h = new HocVien(1, "Giang", "An Giang");
            objectOutputStream.writeObject(h);
            out.close();
            objectOutputStream.close();

            FileInputStream in = new FileInputStream("D:/hocvien.txt");
            ObjectInputStream objectInputStream = new ObjectInputStream(in);
            HocVien h1 = (HocVien)objectInputStream.readObject();
            System.out.println(h1.toString());
            in.close();
            objectInputStream.close();
        }catch(Exception e){
            e.printStackTrace();
        }
        
    }
}

class HocVien implements Serializable{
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
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Address: " + address;
    }

}
