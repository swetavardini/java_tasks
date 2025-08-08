public class Gcd {
    public static void main(String[] args) {

        int a=98;
        int b=56;
        cal(a,b);
    }

    static void cal(int a,int b){
        // boolean run = true;
        while(b!=0){
            int temp = b;
            b =a%b;
            a=temp;
            // System.out.println(a);
        }
        System.out.println(a);
    }
}
