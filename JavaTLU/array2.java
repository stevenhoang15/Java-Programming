import java.awt.SystemColor;
import java.util.Scanner;

public class array2 {
    public static void main(String[] args){
        int chon = 0;
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        do { 
            System.out.println("1. Nhập vào 1 mảng gồm 10 số nguyên.\r\n" + //
                            "2. In ra phần tử có giá trị lớn nhất và nhỏ nhất của mảng này. \r\n" + //
                            "3. Hãy tính và in ra tổng, và trung bình cộng của các phần tử của mảng.\r\n" + //
                            "4. Hãy tính tổng của các phần tử chia hết cho 3 trong mảng.\r\n" + //
                            "5. Đếm xem mảng có bao nhiêu phần tử chẵn và in kết quả.\r\n" + //
                            "6. Hiển thị nội dung mảng.\r\n" + //
                            "7. Kết thú");
            chon = input.nextInt();
            switch (chon) {
                case 1 :
                    for(int i = 0; i < arr.length; i++){
                        System.out.print("Moi nhap so thu " + (i + 1) + ":");
                        arr[i] = input.nextInt();
                    }
                    break;            
                case 2:
                    int min = arr[0];
                    int max = arr[0];
                    for (int i : arr) {
                        if(i < min){
                            min = i;
                        }
                        if(i > max){
                            max = i;
                        }
                    }
                    System.out.println("Max:" + max);
                    System.out.println("Min:" + min);
                    break;
                case 3:
                    int sum = 0;
                    for (int i : arr) {
                        sum += i;
                    }
                    System.out.println("Tong:" + sum);
                    System.out.println("AVG = " + (sum / 10));
                    break;
                case 4:
                    int sumDivideBy3 = 0;
                    for (int idx = 0; idx < arr.length; idx++) {
                        if(arr[idx] % 3 == 0){
                            sumDivideBy3 += arr[idx];
                        }
                    }
                    System.out.println("Tong cac so chia het cho 3 la:" + sumDivideBy3);
                    break;
                case 5:
                    int cnt = 0;
                    for (int idx = 0; idx < arr.length; idx++) {
                        if(arr[idx] % 2 == 0){
                            cnt ++;
                        }                       
                    }
                    System.out.println("So cac so chan la:" + cnt);
                    break;
                default:
                    throw new AssertionError();
            }
        } while (chon != 7);
        input.close();
    }
}
