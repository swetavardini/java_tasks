import java.util.*;

public class Invalid {
   

    public static void main(String[] args) {
        String a= "a)b(c)d";
        System.out.println(remove(a,a));  
    }

    static String remove(String s,String aString ) {
        StringBuilder result = new StringBuilder();
        int collect = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                collect++;
            } else if (c == ')') {
                collect--;
            }
            result.append(c);
        }

        StringBuilder fResult = new StringBuilder();
        int extraCollect = 0;
        for (int i = result.length() - 1; i >= 0; i--) {
            char c = result.charAt(i);
            if (c == '(' && extraCollect++ > 0) 
            continue; 
            fResult.append(c);
        }

        return fResult.reverse().toString();
    }
}

