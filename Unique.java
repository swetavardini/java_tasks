import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;

public class Unique {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of array:");
        int n = in.nextInt();
        int[] num1 = new int[n]; //{0,0,1,12,2,2,3,3,3,4,4};// int[]  uniqueNumbers = num1;
        for(int x =0;x<n;x++){
        System.out.println("enter the member "+ (x+1)+" of array:");
        num1[x]=in.nextInt();
        }
        HashSet<Object> uniqueNumbers = new HashSet<>();// uni(num1);

        Arrays.sort(num1);
        for (int num : num1) {
            for (int i = 0; i < num1.length; i++) {
                for (int j = i + 1; j < num1.length; j++) {
                    
            if(uniqueNumbers.add(num)){//&& !uniqueNumbers.add("_")){
            System.out.print(num + " ");
            }}
            in.close();
        }
    }

        // if(uniqueNumbers.add(num1)){
        //     int num[] = num1;
        //         System.out.print(num + " ");
        //         }
        
    }
}


        // boolean found =false ;
        // for (int i = 0; i < num1.length; i++) {
        //     for (int j = i + 1; j < num1.length; j++) {
        //                 if (num1[i] != num1[j]) {
        //                     System.out.println(num1);
        //                     // System.out.println(num1[j]);
        //                         found = true;
        //                         break; 
        //                     }}
        //                 }
  
//     public static void uni(int[] num1) {
//         int index = 0;  
        

//         for (int num : num1) {
//             if (num >= 0) {
//                 num1[index++] = num;
//             }
//         }

//         while (index < num1.length) {
//             num1[index++] = 0;
//         }

       
//     }
// }


