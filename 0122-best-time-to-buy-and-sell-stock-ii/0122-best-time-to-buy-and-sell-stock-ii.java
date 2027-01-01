class Solution {
    public int maxProfit(int[] prices) {
        int buy = 0 ;
        int hold = Integer.MIN_VALUE;

        for(int price : prices){
            int prevBuy = buy;
            int prevHold = hold;

            buy = Math.max(prevBuy, prevHold + price);
            hold = Math.max(prevHold, prevBuy - price);
        }
        return buy;
    }
}