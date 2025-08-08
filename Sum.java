public class Sum{
    public static void main(String[] args) {
        int num=1234;
        adding(num);
    }

    static void adding(int num){
        int sum =0;
        int rem =0;
        while (num > 0) {
        rem = num % 10;
         num = num/10;
         System.out.println(rem);
         sum +=rem;
        }       
        System.out.println(sum);
    }
}
