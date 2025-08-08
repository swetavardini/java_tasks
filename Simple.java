import java.util.Arrays;

public class  Simple{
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

        char[] char1= new char[10];
        for(int i = 0; i < str.length(); i++)
        {
            char1[i]  = str.charAt(i);
        }
        return char1;
    }
}
