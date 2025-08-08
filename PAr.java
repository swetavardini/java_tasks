import java.util.ArrayList;
import java.util.List;

public class Par {

    public static void main(String[] args) {
        int n = 3;
        List<String> combinations = par(n);
        System.out.println(combinations);
    }

    static List<String> par(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0, 0, n);
        return result;
    }

   static void backtrack(List<String> result, String current, int start, int end, int max) {
        if (current.length() == max * 2) {
            result.add(current);
            return;
        }

        if (start < max) {
            backtrack(result, current + "(", start + 1, end, max);
        }

        if (end < start) {
            backtrack(result, current + ")", start, end + 1, max);
        }
    }

    
}

