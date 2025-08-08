// import java.util.*;

// public class Number {
//     public static void main(String[] args) {
//         Map <String,Integer> num = new HashMap<>();
//         num.put("I", 1);
//         num.put("II", 2);

//     }
// }

//TICKET BOOKING

import java.util.*;

public class Number {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Map<Integer, String> num = new HashMap<>();
        num.put(1, "seat1");
        num.put(2, "seat2");
        num.put(3, "seat3");
        num.put(4, "seat4");

        System.out.println("The Available seats are: " + num);
        System.out.print("Enter seat number to book: ");
        int select = in.nextInt();
        in.nextLine(); 

        Map<Integer, String> snacks = new HashMap<>();
        snacks.put(1, "coke");
        snacks.put(2, "popcorn");
        snacks.put(3, "tacos");
        snacks.put(4, "combo");
        // boolean run = true;
        // System.out.println("The Available seats are: " + num);


        // while(run){

            if (num.containsKey(select)) {
                System.out.println("The seat " + num.get(select) + " is booked.");
                num.remove(select); 
            } 

            else {
                System.out.println("Seat not available.");
            }

            System.out.println("The remaining seats are: " + num);

            System.out.print("Do you want snacks (yes/no): ");
            String opinion = in.nextLine();

            System.out.println("Available snacks: " + snacks);


            if (opinion.equalsIgnoreCase("yes")) {
                System.out.println("Available snacks: " + snacks);
            }

            System.out.print("Pick your snacks:");
            int snacksOpinion = in.nextInt();

            if(snacks.containsKey(snacksOpinion)) {
                
                switch(snacksOpinion){
                    case 1:
                    System.out.println("The " +snacks.get(snacksOpinion)+ " = " + 200 +" snack is ordered.");
                    snacks.remove(snacksOpinion);
                    break;

                    case 2:
                    System.out.println("The " +snacks.get(snacksOpinion)+ " = " + 100 +" snack is ordered.");
                    snacks.remove(snacksOpinion);
                    break;

                    case 3:
                    System.out.println("The " +snacks.get(snacksOpinion)+ " = " + 150 +" snack is ordered.");
                    snacks.remove(snacksOpinion);
                    break;

                    case 4:
                    System.out.println("The " +snacks.get(snacksOpinion)+ " = " + 300 +" snack is ordered.");
                    snacks.remove(snacksOpinion);
                    break;

                    default :
                    System.out.println("it is not a valid choice" );
                    System.out.println("The snacks are: " + snacks.size() + " = "+snacks );

                }
                
            }
            // System.out.println("The remaining seats are: " + snacks.size() + " = "+snacks );


            in.close();
    
        }
    }
// }

    



