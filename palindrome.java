public class Palindrome{
    public static void main(String[] args) {
        int num=1221;
        int real = num;
        int rem =0;
        int reversed =  0;
        while (num > 0) {
        rem = num % 10;
        reversed = reversed *10+rem;
         num = num/10;
        //  System.out.println(reversed);
         }
        //  System.out.println(num + reversed);
        System.out.println(real );

        if(real == reversed){
            System.out.println("True");
         }
         else{
            System.out.println("False");
         }
    }
}