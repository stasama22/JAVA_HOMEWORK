package homework1;
import java.util.Scanner;
public class task7 {
    public static int FindNumberTest(int [] array, int num){
        int ind = -1;
        for(int i = 0; i < array.length; i++){
            if(array[i] == num){
                ind = array[i];
            }
        }
        return ind;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int[] array = new int[num];
        for (int i = 0; i < num; i++){
            array[i] = scan.nextInt();
        }
        int val = scan.nextInt();
        int n = FindNumberTest(array, val);
        System.out.println(n);
    }
}
