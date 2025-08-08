public class Reverse{
    public static void main(String[] args) {
        int num=54321;
        rev(num);
    }

    static void rev(int num){
        int rem =0;
        while (num > 0) {
        rem = num % 10;
         num = num/10;
         System.out.println(rem);
        }       
        
    }
}