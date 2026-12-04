class Solution {
    public int lengthOfLongestSubstring(String s) {
        // lastSeen[ch] stores the character's previous index + 1.
        // A value of 0 means that the character has not been seen yet.
        int[] lastSeen = new int[128];

        int start = 0;
        int longest = 0;

        for (int end = 0; end < s.length(); end++) {
            char ch = s.charAt(end);

            // If ch is already inside the current window, jump start to the
            // position after its previous occurrence. Never move start back.
            start = Math.max(start, lastSeen[ch]);

            int currentLength = end - start + 1;
            longest = Math.max(longest, currentLength);

            lastSeen[ch] = end + 1;
        }

        return longest;
    }
}
