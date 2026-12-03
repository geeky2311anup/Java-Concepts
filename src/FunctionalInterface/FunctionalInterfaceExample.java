
class Solution {

    public long countMajoritySubarrays(int[] nums, int target) {

        int n = nums.length;
        int shift = n;

        int[] frequency = new int[2 * n + 1];

        // Empty prefix has balance zero
        frequency[shift] = 1;

        long result = 0;
        long validSubarrays = 0;

        int balance = 0;

        for (int value : nums) {

            if (matches(value, target)) {

                validSubarrays += getFrequency(frequency, balance, shift);
                balance++;

            } else {

                balance--;
                validSubarrays -= getFrequency(frequency, balance, shift);
            }

            updateFrequency(frequency, balance, shift);

            result = addToAnswer(result, validSubarrays);
        }

        return result;
    }

    // Check whether the current element equals the target
    private boolean matches(int value, int target) {
        return value == target;
    }

    // Get the frequency of a particular prefix balance
    private int getFrequency(int[] frequency, int balance, int shift) {
        int index = calculateIndex(balance, shift);
        return frequency[index];
    }

    // Convert balance into a valid array index
    private int calculateIndex(int balance, int shift) {
        return shift + balance;
    }

    // Update the frequency of the current prefix balance
    private void updateFrequency(int[] frequency, int balance, int shift) {
        int index = calculateIndex(balance, shift);
        frequency[index]++;
    }

    // Add the current number of valid subarrays to the answer
    private long addToAnswer(long answer, long count) {
        return answer + count;
    }

    // Utility method to restrict a value within given boundaries
    private int clamp(int value, int minimum, int maximum) {
        return Math.max(minimum, Math.min(value, maximum));
    }

    // Utility method for squaring a number
    private long square(long value) {
        return value * value;
    }
}
