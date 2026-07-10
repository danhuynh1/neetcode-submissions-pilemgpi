class Solution {
    public boolean checkInclusion(String s1, String s2) {
        //impossible to find a permutation of s1 in s2
        if (s1.length() > s2.length()) {
            return false;
        }


        int[] s1Count = new int[26];
        int[] s2Count = new int[26];
        //go through every character in s1 and s2 and update the counts
        for (int i = 0; i < s1.length(); i++) {
            s1Count[s1.charAt(i) - 'a']++;
            s2Count[s2.charAt(i) - 'a']++;
        }

//check initial amount of matches.
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Count[i] == s2Count[i]) {
                matches++;
            }
        }

//Sliding Window
        int l = 0;
        //right pointer at s1
        for (int r = s1.length(); r < s2.length(); r++) {
            // All Matches
            if (matches == 26) {
                return true;
            }

            //Get Index at R
            int index = s2.charAt(r) - 'a';

            s2Count[index]++;
            //if the count is now the same, we have a new match
            if (s1Count[index] == s2Count[index]) {
                matches++;
//if the count is now exactly +1, we no longer have a match
            } else if (s1Count[index] + 1 == s2Count[index]) {
                matches--;
            }

//we need to remove the character at the left index
            index = s2.charAt(l) - 'a';
            s2Count[index]--;
            if (s1Count[index] == s2Count[index]) {
                matches++;
            } else if (s1Count[index] - 1 == s2Count[index]) {
                matches--;
            }
            l++;
        }
        //check if there was 26 matches
        return matches == 26;
    }
}

