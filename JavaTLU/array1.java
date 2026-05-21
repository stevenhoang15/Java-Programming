
import java.util.Scanner;

public class array1{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] arr1 = new int[10];
        int sum = 0;
        for(int i = 0; i < arr1.length; i++){
            System.out.print("Moi nhap so thu " + (i+1) + ":");
            arr1[i] = input.nextInt();
            sum += arr1[i];
        }

        int sumDivideBy3 = 0;
        int cnt = 0;
        for(int i = 0; i < arr1.length; i++){
            if(arr1[i] % 3 == 0){
                sumDivideBy3 += arr1[i];
            }

            if(arr1[i] % 2 == 0){
                cnt ++;
            }
        }
        input.close();
        System.out.println("Tong cac phan tu la:" + sum);
        System.out.println("Tong cac phan tu chia het cho 3 la:" + sumDivideBy3);
        System.out.println("So so chan la:" + cnt);
    }
}