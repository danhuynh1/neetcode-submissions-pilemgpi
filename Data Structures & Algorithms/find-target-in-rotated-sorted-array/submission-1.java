class Solution {
    public int search(int[] nums, int target) {
        int l = 0, r = nums.length - 1;
        
        while(l<=r){   

            int mid = (l+r) / 2;
            if (nums[mid]== target){
                return mid;
            }

            //We have a Left Sorted Array.
            if(nums[l]<= nums[mid]){

                //Making sure Target is between left and middle
                if (target >= nums[l] && target < nums[mid]){
                    r = mid - 1;
                }else{
                    l = mid + 1;
                }
            //We have a Right Sorted Array
            }else{
                //Making Sure target is between the middle and the right
                if (target > nums[mid] && target<= nums[r]){
                    l = mid +1;
                }else{
                    r = mid -1;
                }
            }
        }
        return -1;
    }
}
