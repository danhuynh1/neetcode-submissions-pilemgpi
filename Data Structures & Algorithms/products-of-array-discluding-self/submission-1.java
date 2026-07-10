class Solution {
     public int[] productExceptSelf(int[] nums) {
    int prefix = 1, postfix = 1;
    int[] product = new int[nums.length];

    for (int i = 0; i < nums.length; i++){
        product[i] = (prefix);
        prefix = prefix*nums[i];
    }
    for (int i = nums.length-1; i >=0; i--){
        product[i] = (postfix * product[i]) ;
        postfix = postfix * nums[i];
    }

        return product;
    }
}  
