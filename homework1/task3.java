package homework1;
import java.util.Scanner;

public class task3 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int sum = 0;
        for(int i = 0; i < num; i++){
            int n = scan.nextInt();
            sum += n;
        }
        sum = sum / num;
        System.out.println(sum);
    }
}
