package homework1;
import java.util.Scanner;

public class task_2 {
    public static int FactorialTest(int x){
        if (x == 1){
            return 1;
        } 
        if (x == 0){
            return 1;
        }
        return FactorialTest(x - 1) * x;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int val = FactorialTest(num);
        System.out.println(num);
    }
}
