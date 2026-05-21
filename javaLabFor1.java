public class javaLabFor1 {
    public static void main(String[] args){
        CheckDivisible c = new CheckDivisible();
        CheckEven check = new CheckEven();

        c.Check();
        check.Check();
    }
}

class CheckDivisible{
    void Check(){
        int sum = 0;
        float avg;
        int count = 0;
        for(int i = 200; i<= 600; i++){
            if(i % 3 == 0){
                count ++;
                sum += i;
            }
        }
        System.out.println("Sum = " + sum);
        avg = (float)sum / count;
        System.out.println("AVG = " + avg);
    }
}

class CheckEven{
    void Check(){
        for (int i = 50; i <= 100; i++){
            if(i % 2 != 0){
                if(i % 7 == 0){
                    System.out.print(i + "  ");
                }
            }
        }
    }
}
