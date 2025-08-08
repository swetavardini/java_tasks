import java.util.Scanner;

public class Chocolate {

    // boolean val = true;
    // int r = 8/3;
    // System.out.println(r);
    public static void calc(){
        Scanner scan = new Scanner(System.in);
        boolean val = true;
        int result;
    while(val){
        System.out.println("enter the total amount");
        int t = scan.nextInt();
        System.out.println("enter the cost price");
        int cp = scan.nextInt();
        System.out.println("enter the wrappers to to get a chocolate");
        int m = scan.nextInt();
        int ch = t/cp;
        int n = ch/m;
        int fin = ch+n;
        if(fin==m||fin>=m){
            result = fin/m;
            int every = fin+result;
            System.out.println("the no of chocolates"+every);
        }
        else
        System.out.println("the no of chocolates"+fin);
        // int r = ch/m;
        // if(r==1)

    }

}
public static void main (String[]args){

    calc();
}
}