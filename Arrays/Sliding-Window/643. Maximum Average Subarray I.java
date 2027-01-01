// LeetCode 643: Maximum Average Subarray I
// Status: Previously practiced or indexed in our study notes; final code unavailable.
// Recall: Fixed-size window.
// TODO: Paste your own final Java solution here after re-solving.
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        double maxSum = Integer.MIN_VALUE;

        int left = 0;
        int right = 0;
        double windowSum = 0.0;

        while (right < nums.length) {

            int windowLength = right - left  + 1;
            windowSum = windowSum + nums[right];

            if(windowLength == k) {
                maxSum = Math.max(maxSum, windowSum);
                windowSum = windowSum - nums[left];
                left++;                    
            }

            right++;
        }

        return maxSum/k;

    }
}
