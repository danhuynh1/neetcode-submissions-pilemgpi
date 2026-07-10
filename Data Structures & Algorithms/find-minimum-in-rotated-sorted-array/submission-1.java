class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;
        
        while(l<=r){
            //The num array is fully sorted with no rotations
            if (nums[l]<= nums[r]){
                return nums[l];
            }
            
            int mid = (l+r) / 2;

            //is the middle number apart of the left sorted portion
            if(nums[mid]>= nums[l]){
                //so we look at the right half
                l = mid + 1;
            }else{
                //otherwise we look at the left half
                r = mid;
            }
        }
        return 0;
    }
}
