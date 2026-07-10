class Solution {


    // Go through each string in the list,
    // append to string by taking the length of the string,
    // followed by a delimiter #, then the string itself s
    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();
        for (String s : strs){
            res.append(s.length()).append("#").append(s);
        }
        return res.toString();
    }


    //Given a single encoded string:
    // i will be the position we are through the string
    // j will be our value for the length of the string
    // go through the string until we reach the delimiter

    // we get the length of the string from (i,j)
    // move the pointer i to current position j + length of string to reach the next str in list
    //add the string to array and loop to get the next number and delimiter
    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < str.length()){
            int j = i;

            while (str.charAt(j) != '#' )
                j++;
            int length = Integer.valueOf(str.substring(i,j));
            i = j+1+length;

            res.add(str.substring(j+1,i));
        }
        return res;
    }
}
