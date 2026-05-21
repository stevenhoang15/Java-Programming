public class javaWhileLab1 {
    public static void main(String [] args){
        int i = 20;
        while(i <= 50){
            if(i % 3 == 0){
                System.out.print(i + " ");
            }
            i++;
        }

        int sum = 0;
        int j = 1;
        while( j <= 100){
            sum += j;
            j++;
        }

        System.out.println("Sum = " + sum);

    }
}

