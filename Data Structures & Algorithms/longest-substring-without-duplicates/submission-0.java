class Solution {
    public int lengthOfLongestSubstring(String s) 
    {
        HashSet<Character> charSet = new HashSet<>(); 

        int l = 0; 
        int length = 0; 

        for (int r = 0; r < s.length(); r++)
        {
            while (charSet.contains(s.charAt(r)))
            {
                charSet.remove(s.charAt(l));
                l++;
            }
            charSet.add(s.charAt(r));
            length = Math.max(length, r - l + 1);
        }
        return length; 
    }
}

/*
Pseudocode:
1. Loop through string.
2. If the HashSet has the letter in that string, remove it frm the hashset and increase l. 

*/
