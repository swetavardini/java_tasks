import java.util.*;

public class Theater {
    public static void main(String[] args) {
        ArrayList<Object> alist =new ArrayList<>();///integer --- only supports integers alone -- homogenous 
        alist.add(1);
        alist.add(2);
        alist.add(3);
        while (!alist.isEmpty()) {
            userInput(alist);
            System.out.println("house full");
        }
    }


static void userInput(ArrayList<Object> alist){
    Scanner scan = new Scanner(System.in);
    System.out.println("enter the seats:");
    int ss = scan.nextInt();
    int index =alist.indexOf(ss);
    alist.remove(index);
    scan.close();
    
}

}