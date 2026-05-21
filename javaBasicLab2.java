import java.util.Scanner;

public class javaBasicLab2 {
    public static void main(String [] args){
        OddOrEven o = new OddOrEven();
        o.CheckNumber();

        Max m = new Max();
        m.FindMax();
    }

    public static class OddOrEven{
        public static void CheckNumber(){
            int a;
            Scanner input = new Scanner(System.in);
            System.out.println("Moi nhap so a:");
            a = input.nextInt();
            if(a % 2 == 0){
                System.out.println("a is odd");
            }
            else{
                System.out.println("a is even");
            }
            input.close();
        }
    }

    public static class Max{
        public static void FindMax(){
            float a;
            float b;
            float c;
            Scanner input = new Scanner(System.in);
            System.out.println("Moi nhap so a:");
            a = input.nextInt();

            System.out.println("Moi nhap so b:");
            b = input.nextInt();

            System.out.println("Moi nhap so c:");
            c = input.nextInt();
            float max = a;

            if(b > a)
            {   if(c > a)
                    {max = c;}
                else 
                    max = b;
            }   
            System.out.println("MAX = " + max);
            input.close();
        }
    }
}
