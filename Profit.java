public class Profit {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println(profit(prices)); 
    }

    static int profit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        // int  minPrice = 4;
        // System.out.println(minPrice); 
        int profit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else if (price - minPrice > profit) {
                profit = price - minPrice;
            }
        }

        return profit;
    }

    
}