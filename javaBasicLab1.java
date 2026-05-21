import java.util.Scanner;

public class javaBasicLab1 {
    public static void main( String [] args){
        System.out.println("Chuong trinh tinh tong 3 so");
        System.out.println("-------------------------");
        Scanner s = new Scanner(System.in);
        int a;
        int b;
        int c;
        System.out.print("Moi nhap so thu nhat:");
        a = s.nextInt();
        System.out.println("");

        System.out.print("Moi nhap so thu hai:");
        b = s.nextInt();
        System.out.println("");

        System.out.print("Moi nhap so thu ba:");
        c = s.nextInt();
        System.out.println("");
        int tong = a + b + c;
        System.out.print("Tong 3 so la:" + tong);
        System.out.println("");
        s.next();

        System.out.println("Bai 2");
        System.out.println("-------------------------");
        MyMath m = new MyMath();
        m.myCaculator();
        s.close();
    }

    public static class MyMath{
        public static void myCaculator(){
            int a;
            Scanner input = new Scanner(System.in);
            System.out.println("Nhap so:");
            a = input.nextInt();
            double square = Math.pow(a, 2);
            System.out.println("Binh phuong cua so a: " + square);
            double cube = Math.pow(a, 3);
            System.out.println("Lap phuong cua so a: " + cube);
            input.close();
        }
    }
}
