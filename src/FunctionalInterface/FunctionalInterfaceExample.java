class Solution {

    public long countMajoritySubarrays(int[] nums, int target) {

        int n = nums.length;
        int offset = n;

        int[] freq = new int[2 * n + 1];
        freq[offset] = 1;

        long answer = 0;
        long currentCount = 0;
        int balance = 0;

        for (int num : nums) {

            if (num == target) {
                currentCount += freq[offset + balance];
                balance++;
            } else {
                balance--;
                currentCount -= freq[offset + balance];
            }

            freq[offset + balance]++;
            answer += currentCount;
        }

        return answer;
    }
}
