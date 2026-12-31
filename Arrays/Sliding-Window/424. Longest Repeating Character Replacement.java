// LeetCode 424: Longest Repeating Character Replacement
// Status: Previously practiced or indexed in our study notes; final code unavailable.
// Recall: Window length minus max frequency.
// TODO: Paste your own final Java solution here after re-solving.
class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int right = 0;

        int[] freq = new int[26];
        int maxFreq = 0;
        int maxLength = 0;;

        while(right < s.length()) {

            freq[s.charAt(right) - 'A']++;

            int length  = right - left + 1;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);

            int required = length - maxFreq;

            if(required > k ) {
                char leftElement = s.charAt(left);
                freq[leftElement - 'A']--;
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }

        return maxLength;
    }
}
