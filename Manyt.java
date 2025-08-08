import java.util.Scanner;

public class Manyt {
    static boolean found = false; 

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] num1 = {2, 4, 7, 8, 15, 6};
        
        System.out.print("Enter target value: ");
        int target = in.nextInt();
        
        for (int r = 2; r <= num1.length; r++) {
            if (!found) {
                findCombinations(num1, target, new int[r], 0, 0);
            }
        }

        if (!found) {
            System.out.println("No combination found that adds up to the target.");
        }

        in.close();
    }

    public static void findCombinations(int[] arr, int target, int[] combination, int start, int count) {
        if (found) return;  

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
                found = true;  
            }
            return;
        }

        for (int i = start; i < arr.length; i++) {
            combination[count] = arr[i];
            findCombinations(arr, target, combination, i + 1, count + 1);  
        }
    }
}