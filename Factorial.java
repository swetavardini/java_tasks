import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        fac(num);
    }

    static void fac(int num){
            // for(int n=1;n<=num;n++){
                if(num==1){
            System.out.println(num);
                }
                else
                int res= num*fac(num-1);
                System.out.println();
            // }
            System.out.println(num);
        }
    }