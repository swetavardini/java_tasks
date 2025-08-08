import java.util.Arrays;

public class Simple1{
    public static void main(String[] args) {
        String name = "swetavrdini";
        String name1 = new String("soundarraj");
        // int[] strchar = {13,56};


        System.out.println(name);
        System.out.println(name1);
        System.out.println(Arrays.toString(stringSplitter(name1)));
        System.out.println(Arrays.toString(stringSplitter1(name)));

         
    }
    static String[] stringSplitter(String str){
        
        String[] sarr = str.split(str);
        return sarr;
    }

    static String[] stringSplitter1(String str){

        String[] sarr1 = new String[str.length()];

        for(int i=0;i<str.length();i++){  
        sarr1[i] = str.substring(i,i+1);
        }
        return sarr1;
    }
}

