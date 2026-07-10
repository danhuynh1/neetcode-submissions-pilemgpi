class Solution {

    public int search(int[] nums, int target) {
        //2 Pointers, at the begining and end of the array.
        int l = 0, r = nums.length - 1;
        while (l<=r){
            //get the middle of the array.
            int m = l + ((r-l) / 2);
//if eliminate the side of the area divided by the
// middle depending on the target is greater/less than
            if (nums[m] > target){
                r  = m - 1;
            }else if (nums[m]< target){
                l = m+1;
            }else{
                return m;
            }
        }
        return -1;
    }
}
