package DsaProblems;

import java.util.Arrays;

public class StockBuySell {

    // Buy Sell 1: at most ONE transaction.
    public static int maxProfitOne(int[] prices) {
        int minPrice = Integer.MAX_VALUE, best = 0;
        for (int p : prices) {
            minPrice = Math.min(minPrice, p);
            best = Math.max(best, p - minPrice);
        }
        return best;
    }

    // Buy Sell 2: UNLIMITED transactions.
    public static int maxProfitUnlimited(int[] prices) {
        int profit = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }
        return profit;
    }

    // Buy Sell 3: at most TWO transactions.
    public static int maxProfitTwo(int[] prices) {
        int buy1 = Integer.MIN_VALUE, sell1 = 0;
        int buy2 = Integer.MIN_VALUE, sell2 = 0;
        for (int p : prices) {
            buy1  = Math.max(buy1, -p);
            sell1 = Math.max(sell1, buy1 + p);
            buy2  = Math.max(buy2, sell1 - p);
            sell2 = Math.max(sell2, buy2 + p);
        }
        return sell2;
    }

    // Buy Sell 4: at most K transactions.
    public static int maxProfitK(int k, int[] prices) {
        int n = prices.length;
        if (n < 2 || k <= 0) return 0;

        // A transaction needs 2 different days, so k >= n/2 is the same as unlimited
        if (k >= n / 2) {
            return maxProfitUnlimited(prices);
        }

        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE);

        for (int p : prices) {
            for (int j = 1; j <= k; j++) {
                buy[j]  = Math.max(buy[j], sell[j - 1] - p);
                sell[j] = Math.max(sell[j], buy[j] + p);
            }
        }
        return sell[k];
    }

    // Buy Sell with Cooldown: UNLIMITED transactions, but after selling you must wait one day before buying.
    public static int maxProfitCooldown(int[] prices) {
        int hold = Integer.MIN_VALUE; // holding a stock
        int sold = 0;                 // just sold today (cooldown tomorrow)
        int rest = 0;                 // not holding, free to buy
        for (int p : prices) {
            int prevSold = sold;
            sold = hold + p;
            hold = Math.max(hold, rest - p);
            rest = Math.max(rest, prevSold);
        }
        return Math.max(sold, rest);
    }

    // Buy Sell with Transaction Fee: UNLIMITED transactions, pay fee on each sell.
    public static int maxProfitFee(int[] prices, int fee) {
        int hold = Integer.MIN_VALUE, cash = 0;
        for (int p : prices) {
            hold = Math.max(hold, cash - p);
            cash = Math.max(cash, hold + p - fee);
        }
        return cash;
    }

    public static void main(String[] args) {
        int[] p1 = {7, 1, 5, 3, 6, 4};
        int[] p2 = {3, 3, 5, 0, 0, 3, 1, 4};

        System.out.println("Buy Sell 1 (one txn):        " + maxProfitOne(p1));        // 5
        System.out.println("Buy Sell 2 (unlimited):      " + maxProfitUnlimited(p1));  // 7
        System.out.println("Buy Sell 3 (two txns):       " + maxProfitTwo(p2));        // 6
        System.out.println("Buy Sell 4 (k = 2):          " + maxProfitK(2, p2));       // 6

        // The generic k version reproduces the first three answers
        System.out.println("k = 1   on p1 (= Buy Sell 1): " + maxProfitK(1, p1));      // 5
        System.out.println("k = 100 on p1 (= Buy Sell 2): " + maxProfitK(100, p1));    // 7
        System.out.println("k = 2   on p2 (= Buy Sell 3): " + maxProfitK(2, p2));      // 6

        int[] p3 = {1, 2, 3, 0, 2};
        int[] p4 = {1, 3, 2, 8, 4, 9};
        System.out.println("Cooldown:                    " + maxProfitCooldown(p3));   // 3
        System.out.println("Fee = 2:                     " + maxProfitFee(p4, 2));     // 8
    }
}
