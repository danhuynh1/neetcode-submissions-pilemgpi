class Solution {
   public int longestConsecutive(int[] nums) {

        int longest = 0;
        int length = 0;
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int num : nums){
            length = 0;
            if (!set.contains(num-1)){
                int current = num;
                while(set.contains(current++)){
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }

        return longest;
    }
}
