import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;

public class Birthday{
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        System.out.println("enter the age of a kid:");
        int size = scan.nextInt();
        int[] arr = new int[size];
        for(int i =0;i<size;i++){
            System.out.println("enter the birthday candle height:");
            arr[i] =scan.nextInt();
            System.out.println("enter the birthday "+ (i+1) +"candle height:");

        }
        int max = Collections.max(Arrays.asList(arr));

    }
}