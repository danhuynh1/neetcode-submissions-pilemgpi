class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        //The rate of eating can be between 1 ... Max number of bananas in pile
        int l = 1, r = Arrays.stream(piles).max().getAsInt();
        
        //Initialize to Max Bananas.
        int res = r;


//Implement Binary Search
        while (l<=r){
            int k = (l+r) / 2;
            int hours = 0;

//Determine how long it takes to eat the whole pile
//at the current rate
            for (int pile : piles){
                hours += Math.ceil((double) pile / k);
            }

//the total time to eat the whole pile is less than number of hours we have.. so its possible solution.
//we only ever meet possible solutions that are smaller rates.
//otherwise we move the left pointer.
            if (hours <= h){
                res = k;
                r = k-1;
            }else{
                l = k+1;
            }
        }
        return res;
    }
}
