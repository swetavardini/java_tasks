import java.util.Scanner;
import java.util.Arrays;

public class Add {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int n = in.nextInt();
        int[] num1 = new int[n]; //{0,0,1,12,2,2,3,3,3,4,4};// int[]  uniqueNumbers = num1;
        for(int x =0;x<n;x++){
        System.out.println("enter the member "+ (x+1)+" of array:");
        num1[x]=in.nextInt();
        }

        // Arrays.sort(num1);
        num1[n-1]=num1[n-1]+1;
        for (int num : num1) {
            System.out.println(num +" ");
            }

        if(num1[n-1]>9){
            int[] newArray= Arrays.copyOf(num1, n+1);//to create a new array to increase the n(size)
            int numl = num1[n-1];
             int temp = num1[n-1];
             int num = numl % 10;
          int rem = numl / 10;
          System.out.println(num);
          System.out.println(temp);
          System.out.println(rem);

          newArray[n-1] = rem;
          newArray[n] = num;

          num1 = newArray;
        
        }
        System.out.println("Array after modification: " + Arrays.toString(num1));
            in.close();
        }
    }
