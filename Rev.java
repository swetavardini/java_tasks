import java.util.Scanner;

public class Rev {
Scanner in = new Scanner(System.in);


    public static void main(String[] args) {
        char[] s = {'a','b','c'};
        rev(s);
        System.out.println(s); 
    }

    public static void rev(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char temp = s[left];
            s[left] = s[right]; 
            s[right] = temp;
            left++;
            right--;
        }
    }
}

