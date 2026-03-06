package homework1;
import java.util.Scanner;

public class task6 {
    public static void Remove(int[] array, int val){
        int count = 0;
        for (int num : array) {
            if (num == val) {
                count++;
            }
        }
        int[] arr = new int[count];
        int ind = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] != val){
                arr[ind++] = array[i];
            }
        }
        array = arr;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int[] array = new int[num];
        for(int i = 0; i< num; i++){
            array[i] = scan.nextInt();
        }
        int val = scan.nextInt();
        Remove(array, val);
    }
}
