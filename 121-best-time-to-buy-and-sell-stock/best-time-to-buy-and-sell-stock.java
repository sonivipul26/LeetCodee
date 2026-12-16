class Solution {
    public int maxProfit(int[] prices) {
        int day=prices[0];
        int profit=0;
        for(int price:prices){
            if(price<day){
                day=price;
            }else if(price-day>profit){
                profit=price-day;
            }
        }
        return profit;
    }
}