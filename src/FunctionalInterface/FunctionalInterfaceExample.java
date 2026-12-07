# Count Majority Subarrays

## Problem
Given an integer array `nums` and an integer `target`, count the number of subarrays in which `target` appears more than half the length of the subarray.

## Java Solution

```java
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
```

## Intuition

Convert the array into a sequence of `+1` and `-1`:

- If an element equals `target`, assign `+1`.
- Otherwise, assign `-1`.

A subarray has `target` as its majority element exactly when its transformed sum is positive.

We use prefix balances and a frequency array to count such subarrays efficiently.

## Approach

1. Maintain `balance`, the prefix sum of the transformed array.
2. `freq[x + offset]` stores how many times prefix balance `x` has occurred.
3. Initially, `freq[offset] = 1` because the empty prefix has balance zero.
4. When the current element equals `target`:
   - Add the frequency of the current balance to `currentCount`.
   - Increase the balance by one.
5. Otherwise:
   - Decrease the balance by one.
   - Subtract the frequency of the updated balance from `currentCount`.
6. Update the frequency of the new balance.
7. Add `currentCount` to the final answer.

## Dry Run

Consider:

```text
nums = [1, 2, 1]
target = 1
```

Transformed array:

```text
[+1, -1, +1]
```

| Element | Balance | Current Count | Answer |
|---|---:|---:|---:|
| 1 | 1 | 1 | 1 |
| 2 | 0 | 0 | 1 |
| 1 | 1 | 2 | 3 |

The valid subarrays are:

- `[1]` (first element)
- `[1]` (last element)
- `[1, 2, 1]`

Therefore, the answer is `3`.

## Complexity Analysis

- **Time Complexity:** `O(n)` — each element is processed once.
- **Space Complexity:** `O(n)` — the frequency array stores prefix-balance frequencies.

## Summary

The solution uses a transformed prefix-balance technique and a frequency array to count majority subarrays in linear time.
