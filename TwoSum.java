import java.util.Scanner;

public class TwoSum {
    public static void main (String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the array size:");
        int n = scan.nextInt();
        int number[]=new int[n];//
        for(int i=0;i<n;i++){
            System.out.println("enter the "+ (i+1) +"array number:");
            number[i]=scan.nextInt();
        }
        System.out.println("enter the target:");
        int target = scan.nextInt();
        int[] newArray = {(number),n};
        increasing(number, target);
    scan.close();
}

static void increasing(int[] number,int target){
for(int r =0;r<=number.length;r++){
    for(int k=r+1;r<=number.length;k++ ){
        if(number[r]+number[k]==target){
            display(number, r, k,target);
           // System.out.println(r + " and "+ k +" indexes of " + number + "adds up to " +target);//+ "+" + k+ "adds to give"+target); 
    }
}
}
}
static void display(int[]number,int r,int k,int target){
    System.out.println(r + " and "+ k +" indexes of " + number + "adds up to " +target);//+ "+" + k+ "adds to give"+target);

}
}


