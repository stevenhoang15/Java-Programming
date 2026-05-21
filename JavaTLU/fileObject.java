import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
public class fileObject {
    public static void main(String[] args) {
        try {
            FileOutputStream out = new FileOutputStream("object.txt");
            ObjectOutputStream objectOutput = new ObjectOutputStream(out);
            Employee e = new Employee("Hoang Kiet", 5, 5000);
            objectOutput.writeObject(e);
            out.close();
            objectOutput.close();

            FileInputStream in = new FileInputStream("./object.txt");
            ObjectInputStream objectIn = new ObjectInputStream(in);
            Employee e1 = (Employee) objectIn.readObject();
            System.out.println(e1.toString());
            in.close();
            objectIn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Employee implements Serializable {
    private String name;
    private int experience;
    private double salary;

    public Employee(String name, int experience, double salary) {
        this.name = name;
        this.experience = experience;
        this.salary = salary;
    }
    public Employee() {
    }

    public String toString(){
        return "Name:" + name + "Experience:" + experience + "Salary:" + salary;
    }    
}