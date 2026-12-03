package DsaProblems;

import java.util.Arrays;

public class BestTimeToBuySellStock {

    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};

        int[] result = maxProfit(prices);

        System.out.println("Buy day: " + result[0]);
        System.out.println("Sell day: " + result[1]);
        System.out.println("Profit: " + result[2]);
    }

    private static int[] maxProfit(int[] prices) {

        if (prices == null || prices.length < 2) {
            return new int[]{-1, -1, 0};
        }

        int minPrice = prices[0];
        int minIndex = 0;

        int maxProfit = 0;
        int buyIndex = -1;
        int sellIndex = -1;

        for (int i = 1; i < prices.length; i++) {

            int currentProfit = prices[i] - minPrice;

            // Update only when profit is strictly greater.
            // This preserves the earliest pair in case of ties.
            if (currentProfit > maxProfit) {
                maxProfit = currentProfit;
                buyIndex = minIndex;
                sellIndex = i;
            }

            // Update minimum price after checking today's sale.
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                minIndex = i;
            }
        }

        return new int[]{buyIndex, sellIndex, maxProfit};
    }
}