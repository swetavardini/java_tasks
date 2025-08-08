import java.util.Scanner;

public class A3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter target value: ");
        int target = sc.nextInt();

        System.out.println("The target is " + target);

        int[] arr = {2, 4, 7, 8, 15};
        boolean found = findCombinations(arr, target, 0, new int[2], 0) ||
                        findCombinations(arr, target, 0, new int[3], 0);

        if (!found) {
            System.out.println("No pairs or triplets found that add up to the target.");
        }

        sc.close();
    }

    static boolean findCombinations(int[] arr, int target, int start, int[] combination, int count) {
        if (count == combination.length) {
            int sum = 0;
            for (int num : combination) {
                sum += num;
            }
            if (sum == target) {
                System.out.print("Combination found: ");
                for (int num : combination) {
                    System.out.print(num + " ");
                }
                System.out.println("add up to " + target);
                return true;
            }
            return false;
        }

        boolean found = false;
        for (int i = start; i < arr.length; i++) {
            combination[count] = arr[i];
            found |= findCombinations(arr, target, i + 1, combination, count + 1);  // Recursive call
        }

        return found;
    }
}



//     static void findsum(int[] arr, int target) {
        
        
//         for (int i = 0; i < arr.length; i++) { 
//             // for (int j = i + 1; j < arr.length; j++) {
//             //     for (int k = j + 1; k < arr.length; k++){ 
//                 if (arr[i] + findsum(arr[i]) == target) {
//                     System.out.println(arr[i] + " and " + findsum(arr[i]) + " add up to " + target);
//                     found = true;
//                     break; 
//                 }
//                 else if(arr[i] + findsum(arr[i]) + findsum(arr[i]) == target){
//                     System.out.println(arr[i] + " and " +findsum(arr[i]) + " and " + findsum(arr[i]) +  " add up to " + target);
//                     found = true;
//                     break;  
//                 }
//             }
//         // }

//             if (found) break;
//         // }

//         if (!found) {
//             System.out.println("No pairs found that add up to the target.");
//         }
//     }
// }
