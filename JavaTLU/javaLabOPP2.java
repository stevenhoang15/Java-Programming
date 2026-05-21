import java.util.Scanner;

public class javaLabOPP2 {
    public static void main(String [] args){
        Caculator c = new Caculator();
        Scanner s = new Scanner(System.in);
        System.out.print("Moi nhap so thu nhat:");
        float f1 = s.nextFloat();
        System.out.print("Moi nhap so thu hai:");
        float f2 = s.nextFloat();
        System.out.println("Tong 2 so = " + (c.add(f1, f2)));
        System.out.println("Hieu 2 so = " + (c.mins(f1, f2)));
        System.out.println("Tich 2 so = " + (c.multips(f1, f2)));
        System.out.println("Thuong 2 so = " + (c.devide(f1, f2)));
    }
}

class Caculator{
    public float add(float f1, float f2){
        return f1+f2;
    }
    
    public float mins(float f1, float f2){
        return f1 - f2;
    }

    public float multips(float f1, float f2){
        return f1 * f2;
    }

    public float devide(float f1, float f2){
        return f1 / f2;
    }
}
