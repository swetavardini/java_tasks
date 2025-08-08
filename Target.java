import java.util.Scanner;

public class Target {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter target value: ");
        int target = sc.nextInt();
        
        System.out.println("The target is " + target);
        
        int[] arr = {2, 4, 7, 8, 15};
        findsum(arr, target);
        
        sc.close();
    }
    static void findsum(int[] arr, int target) {
        boolean found = false;
        
        for (int i = 0; i < arr.length; i++) { 
            for (int j = i + 1; j < arr.length; j++) { 
                if (arr[i] + arr[j] >= target) {
                    System.out.println(i + " and " + j);
                    found = true;
                    break; 
                }
                
            }
            if (found) break;
        }

        if (!found) {
            System.out.println("No pairs found that add up to the target.");
        }
    }
}

