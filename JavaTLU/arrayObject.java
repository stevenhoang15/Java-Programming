
import java.util.Scanner;

public class arrayObject {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        SinhVien[] arrSinhViens = new SinhVien[3];
        for(int i = 0; i < arrSinhViens.length; i++){
            arrSinhViens[i] = new SinhVien();
        }
        for (int i = 0; i < arrSinhViens.length; i++) {
            arrSinhViens[i].setId(i);
            System.out.print("Nhap ten cua sinh vien "+ (i + 1) + ":");
            arrSinhViens[i].setName(input.nextLine());
            System.out.print("Nhap tuoi cua sinh vien "+ (i + 1) + ":");
            arrSinhViens[i].setAge(input.nextInt());
            input.nextLine();
            System.out.print("Nhap dia chi cua sinh vien "+ (i + 1) + ":");
            arrSinhViens[i].setAddress(input.nextLine());
        }

        for (SinhVien sinhVien : arrSinhViens) {
            sinhVien.displayDetails();
        }
        input.close();
    }
}

class SinhVien{
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    private String address;

    public SinhVien(int id, String name, int age, String address) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public SinhVien() {
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void displayDetails(){
        System.out.println("Id:" + id);
        System.out.println("Ten:" + name);
        System.out.println("Tuoi:" + age);
        System.out.println("Dia chi:" + address);
        System.out.println("-------------------------");
    }
}