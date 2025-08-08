import java.util.Scanner;

public class Second {
    public static void main(String[] args) {
        
    
    Scanner in = new Scanner(System.in);
    int n =in.nextInt();
    //1,3,4,5,6,8,9
    int[] arr1=new int[n];
    int n1 =in.nextInt();
    int[] arr2=new int[n1];
    //1,5,8,9,2

    inter(arr1, n, n1);
    }

        static void inter(int[]arr1,int arr2,int n){
    for(int i=0;i<n;i++){
        for(int j=i+1;i<n;j++){
            if(i == j){
        System.out.println(i);
        System.out.println(j);
            }

        // System.out.println(arr1[j]);
        }
    }

}
}



