class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> currentChars = new HashMap<>();

        //put every character into the HashMap
        for(char c : t.toCharArray()){
            currentChars.put(c,currentChars.getOrDefault(c,0)+1);
        }

        int need = t.length();
        int left=0;
        int start = 0;
        int minLen = Integer.MAX_VALUE;

        //right side of the sliding window, expanding
        for(int right = 0; right<s.length(); right++){
            char c = s.charAt(right);
        

        //Looking for all characters of the substring, 
        if(currentChars.containsKey(c)){
            if(currentChars.get(c) > 0){
                need--;
            }
            //Update the hashmap
            currentChars.put(c, currentChars.get(c) - 1);
        }
              //Once all characters in the substring are found, 
        //move the left side of the window to shrink and find the substring

        while(need == 0){
            int windowSize = right - left + 1;

            //initiate loop to shrink
            if(windowSize < minLen){
                minLen = windowSize;
                start = left;
            }

            char leftChar = s.charAt(left);
            if(currentChars.containsKey(leftChar)){
                currentChars.put(leftChar,currentChars.get(leftChar)+1);
                //Ends the Loop
                if(currentChars.get(leftChar)>0){
                    need++;
                }
            }
            left++;
        }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);

    }
}

