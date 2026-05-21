
import java.util.Scanner;

public class luong {
    public static void main(String [] args){
        float luong;
        float tamUng;
        float phuCap;

        Scanner input = new Scanner(System.in);

        System.out.print("Moi nhap luong:");
        luong = input.nextFloat();

        System.out.print("Moi nhap tam ung:");
        tamUng = input.nextFloat();

        System.out.print("Moi nhap phu cap:");
        phuCap = input.nextFloat();

        float luongTinhThue = luong * (float)2/7;
        float tongLuong = luong + phuCap - tamUng - luong * (float)5/100;
        System.out.println("Tong luong la:" + tongLuong);

        System.out.println("Luong tinh thue la:" + luongTinhThue);
        float luongThucLinh = tongLuong - luongTinhThue * (float)10 / 100;
        System.out.println("Luong thuc linh la:" + luongThucLinh);
        input.close();
    }
}
