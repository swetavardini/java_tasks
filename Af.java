public class Af {
    public static void main(String[] args) {
        int[] num1 = {0, 1, 0, 3, 12};
        move(num1);

        for (int num : num1) {
            System.out.print(num + " ");
        }
    }

    public static void move(int[] num1) {
        int index = 0;  
        

        for (int num : num1) {
            if (num != 0) {
                num1[index++] = num;
            }
        }

        while (index < num1.length) {
            num1[index++] = 0;
        }
    }
}

