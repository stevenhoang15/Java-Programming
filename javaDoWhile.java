
import java.util.Scanner;

public class javaDoWhile {
    public static void main(String[] args){
        int i = 10;
        do { 
            if(i % 7 == 0){
                System.out.print(i + " ");
            }
            i ++;
        } while (i <= 70);

        bai2 b = new bai2();
        b.work();
    }
}

class bai2{
    void work(){
        Scanner input = new Scanner(System.in);
        int so;
        do { 
            so = input.nextInt();
            if(so % 2 == 0){
                System.out.print(so + " ");
            }
        } while (so != 0);
    }
}
