import java.util.*;

public class Pre {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        pre(nums);
        System.out.println(Arrays.toString(nums));
    }
    static void pre(int[] nums) {
        int n = nums.length, i = n - 2;
        
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        
        if (i >= 0) { 
            int j = n - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }
        
        rev(nums, i + 1, n - 1);
    }
    
    static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    
    static void rev(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }
    
   
}