/*
Problem = Best Time to Buy and Sell Stock
Difficulty = easy
Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
Approach: Greedy / One Pass
Time complexity: O(n) - only one loop
Space Complexity: O(1) - no extra space
*/

package arrays;

class Profit {

    public int maxProfit(int[] prices){
        int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;

        for(int i = 0; i<prices.length;i++) {
            if(prices[i]<minPrice) {
                minPrice= prices[i];
            } if( (prices[i]-minPrice) > maxProfit) {
                maxProfit = prices[i]-minPrice;
            }
        }

        return maxProfit;
    }
}

public class BuySellStock {
    public static void main(String[] args) {

        Profit obj = new Profit();

        int[] prices = {7, 1, 5, 3, 6, 4};
        System.out.println("maximum profit is " + obj.maxProfit(prices));
    }
}
