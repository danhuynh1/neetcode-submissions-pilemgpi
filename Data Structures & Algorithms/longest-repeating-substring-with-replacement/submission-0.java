class Solution {
    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];
        int l = 0, res = 0;

        for (int r = 0; r < s.length(); r++) {
            arr[s.charAt(r) - 'A']++;

            while((r-l+1) - Arrays.stream(arr).max().getAsInt()> k){
                arr[s.charAt(l) - 'A']--;
                l++;
            }
            res = Math.max(res, r - l + 1);

        }
        return res;
    }
}
