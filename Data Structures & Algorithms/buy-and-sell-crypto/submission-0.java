class Solution {
    public int maxProfit(int[] prices) {
       
      int profit = 0, l = 0, r = 1, maxProfit = 0; //left == buying r == selling


      while(r<prices.length){
        if (prices[l]<prices[r]){
          profit = prices[r] - prices[l];
          maxProfit = Math.max(maxProfit,profit);
          }else{
            l=r;
          }
        r+=1;
        }
return maxProfit;
      }

    }

