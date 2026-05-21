
import java.util.Scanner;

public class javaException {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        try{

            System.out.print("Nhap 1 so:");
            String i = s.nextLine();
            int n = Integer.parseInt(i);

            int a = 20/n;
            System.out.print("Nhap 1 chuoi:");
            s.nextLine();
            String str = s.nextLine();
    
            String [] arrStr = new String[10];
            for (int k = 0; k < 11; k++) {
                System.out.print("Nhap vao chuoi thu " + (k+1));
                arrStr[k] = s.nextLine();
            }
        }
        catch(ArrayIndexOutOfBoundsException a){
            System.out.println("Loi truy cap ngoai mang");
        }
        catch(NumberFormatException n){
            System.out.println("Ban phai nhap kieu so");
        }
        catch(NullPointerException n){
            System.out.println(n);
        }
        catch(ArithmeticException a){
            System.out.println("Loi chia cho 0");
        }
        finally{
            System.out.println("Ket thuc khoi try catch");
            s.close();
        }
    }
    
}
