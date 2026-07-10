class Solution {
  public int[] twoSum(int[] nums, int target) {
        int l = 0, r = nums.length - 1, currentSum = -1;

        while (l<r){
            currentSum = nums[l] + nums[r];

            if (currentSum > target) {
                r--;
            } else if (currentSum < target) {
                l++;
            } else {
                return new int[]{l + 1, r + 1};
            }
        }
        return new int[0];
    }
}
