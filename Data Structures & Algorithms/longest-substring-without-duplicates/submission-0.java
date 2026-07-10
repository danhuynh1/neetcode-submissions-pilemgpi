class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int res = 0;
        HashSet<Character> charSet = new HashSet<>();

        //Create a sliding window.
        //add the character at the right pointer to the hashset
        // if encounter an existing character, move the left pointer 
        //calculate the max length of the window

        for(int r = 0; r< s.length(); r++){
            while(charSet.contains(s.charAt(r))){
                charSet.remove(s.charAt(l));
                l++;
            }
            charSet.add(s.charAt(r));
            res = Math.max(res, r - l + 1);
        }
        return res;
    }
}
