import java.util.*;

public class Multiple {
    public static void main(String[] args) {
        String[] name = {"swetavardini","soundarraj"};//array can't be expanded or shrinked // collection is an interfaceas it extends iterable 
          
        // collections is a class with in a collection

        // ArrayList<Integer> alist =new ArrayList<>();
        ArrayList<Object> alist =new ArrayList<>();///integer --- only supports integers alone -- homogenous 
        // Object--- can hold of all datatype values ---heterrogenous

        alist.add(16);
        alist.add(20);


        System.out.println("the details :"+" "+"the name is "+name[0] +"the age is "+alist.get(0));

        // HashMap <String,Integer> ap = new HashMap<>();//--can also be like this as hash is a class 
        Map <String,Integer> ap = new HashMap<>();
        ap.put("age",18);

        System.out.println("the eligible voting age is "+ap.containsValue(18));
    }
}
