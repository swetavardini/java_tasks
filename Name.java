import java.util.Arrays;

public class Name {
    public static void main(String[] args) {
        String name = "swetavrdini";
        String name1 = new String("soundarraj");
        // int[] strchar = {13,56};


        System.out.println(name);
        System.out.println(name1);
        System.out.println(Arrays.toString(stringSplitter(name1)));
         
    }
    static char[] stringSplitter(String str){
        
        // char[] cstr = str.toCharArray(); //use for()
        char[] cstr = str.toCharArray(); //use for()

        return cstr;
    }
}
