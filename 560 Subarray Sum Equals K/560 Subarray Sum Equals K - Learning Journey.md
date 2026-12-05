# LeetCode 560 — Subarray Sum Equals K

- **Difficulty:** Medium
- **Language:** Java
- **Current approach:** Brute Force using two nested loops
- **Topics:** Arrays, Subarrays, Running Sum, Nested Loops, and Edge Cases

> This document records my learning journey from my first attempt to a logically correct brute-force solution. I will study the optimal Prefix Sum + HashMap approach separately.

## 1. Problem Statement

Given an integer array `nums` and an integer `k`, return the total number of contiguous subarrays whose sum equals `k`.

A **subarray** is a continuous part of the original array. The order and positions of the elements must remain unchanged.

For example:

```text
Input: nums = [1, 1, 1], k = 2
Output: 2
```

The two valid subarrays are the first `[1, 1]` and the second `[1, 1]`.

## 2. My Initial Thought Process

I initially decided to solve this problem using two nested loops.

My first idea was:

- Traverse each element using the outer loop.
- If the current element equals `k`, increment the count.
- If the current element is smaller than `k`, use another loop to add the subsequent elements.
- If the running sum becomes equal to `k`, increment the count.
- If the running sum exceeds `k`, break the inner loop because I assumed that adding more elements would only increase the sum.

This reasoning appeared natural when I thought only about positive numbers. The important detail I missed was that the input can also contain negative numbers and zeros.

## 3. My Original Code

```java
class Solution
{
    public int subarraySum(int[] nums, int k)
    {
        int count = 0;
        for(int i = 0; i < nums.size; i++)
        {
            if(nums[i] == k) c++;
            else if(nums[i] < k)
            {
                int sum = nums[i];
                for(int j = i + 1; j < nums.size; j++)
                {
                    sum = sum + nums[j];
                    if(sum == k) c++;
                    else if(sum > k) break;
                }
            }
        }
        return c;
    }
}
```

This version shows my original idea, but it contains both Java syntax mistakes and logical mistakes.

## 4. Syntax Mistakes I Made

I was revising Java after not practising it for some time, and I made two compilation mistakes.

### Using `nums.size` instead of `nums.length`

`nums` is a Java array. Arrays use the `length` property:

```java
nums.length
```

Collections such as `ArrayList` use the `size()` method, while strings use the `length()` method.

### Declaring `count` but using `c`

I declared:

```java
int count = 0;
```

However, I later incremented and returned `c`, which did not exist. I corrected those references to use `count` consistently.

I first fixed these compilation errors without changing the main logic so that I could evaluate the algorithm separately from the Java syntax.

## 5. My First Corrected Code

```java
class Solution
{
    public int subarraySum(int[] nums, int k)
    {
        int count = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] == k) count++;
            else if(nums[i] < k)
            {
                int sum = nums[i];
                for(int j = i + 1; j < nums.length; j++)
                {
                    sum = sum + nums[j];
                    if(sum == k) count++;
                    else if(sum > k) break;
                }
            }
        }
        return count;
    }
}
```

This version corrected my Java compilation mistakes, but the underlying approach still contained several logical errors.

## 6. Logical Mistakes I Identified

### Mistake 1: Assuming the sum always increases

I initially assumed that once the running sum exceeds `k`, no valid subarray can be found by continuing.

That assumption is false because the array can contain negative numbers.

```text
nums = [2, 4, -3]
k = 3
```

The running sum changes as follows:

```text
2
2 + 4 = 6
6 + (-3) = 3
```

My first approach breaks when the sum becomes 6, so it misses the valid subarray `[2, 4, -3]`. I learned that a running sum is not guaranteed to increase.

### Mistake 2: Checking whether `nums[i]` is smaller than `k`

The condition `nums[i] < k` prevents the inner loop from running when the starting element is greater than `k`.

```text
nums = [5, -2]
k = 3
```

Although `5` is greater than `3`, adding `-2` gives the required sum:

```text
5 + (-2) = 3
```

Therefore, I cannot reject a starting position only because its first value is greater than `k`.

### Mistake 3: Thinking about sorting the array

After finding the problems with my conditions, I considered sorting the array. I then learned that sorting would change the problem because subarrays depend on the original order and positions.

```text
Original array: [1, 3, 2]
k = 3
```

In the original array, the valid subarray is:

```text
[3]
```

After sorting, the array becomes:

```text
[1, 2, 3]
```

The sorted array has `[1, 2]` and `[3]`, but `[1, 2]` was not a contiguous subarray in the original input. Sorting creates a different arrangement and changes the answer.

I understood that the real issue was not whether the array was sorted. The issue was my incorrect assumption that the sum always increases.

### Mistake 4: Skipping additional subarrays when `nums[i]` equals `k`

My first corrected code uses an `if` followed by an `else if`. When the current element equals `k`, it increments the count but skips the inner loop completely.

```text
nums = [3, 0, 0]
k = 3
```

The valid subarrays are:

```text
[3]
[3, 0]
[3, 0, 0]
```

The expected count is 3. My original logic counts `[3]` but does not continue checking the longer subarrays that begin at the same position.

## 7. How I Corrected My Approach

I retained my original nested-loop idea but removed the invalid assumptions.

I made these changes:

- Removed the condition `nums[i] < k`.
- Removed the early termination condition `sum > k`.
- Initialized `sum` to zero for every starting position.
- Started the inner loop from `j = i`.
- Checked every possible contiguous subarray.
- Incremented `count` whenever the running sum equals `k`.
- Preserved the original order of the array.

For every `i`, the inner loop extends the subarray one element at a time from `i` to `j`. This guarantees that every possible contiguous subarray is considered exactly once.

## 8. My Final Corrected Code

```java
class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;

            for (int j = i; j < nums.length; j++) {
                sum = sum + nums[j];

                if (sum == k) {
                    count++;
                }
            }
        }

        return count;
    }
}
```

This version checks all contiguous subarrays and works correctly even when the input contains negative numbers or zeros. It is a brute-force solution and is not the optimal approach.

## 9. Another Compilation Error I Encountered

While pasting the corrected code into LeetCode, I accidentally included an additional closing curly bracket.

Every opening curly bracket must have one matching closing curly bracket. An extra bracket outside the class causes a compilation error. This reminded me to check bracket matching carefully when moving code between editors.

## 10. Complexity Analysis

Let `n` be the length of the array.

The outer loop selects each possible starting position. The inner loop performs:

```text
n + (n - 1) + (n - 2) + ... + 1
```

The total number of iterations is:

```text
n(n + 1) / 2
```

Therefore:

- **Best-case time complexity:** `O(n²)`
- **Average-case time complexity:** `O(n²)`
- **Worst-case time complexity:** `O(n²)`
- **Auxiliary space complexity:** `O(1)`

The code always examines every possible start-and-end pair, so its time complexity remains quadratic for all inputs. It uses only a few integer variables in addition to the input, so the auxiliary space is constant.

Although this approach is logically valid, it may cause Time Limit Exceeded for large inputs. I am not claiming that this exact code passed all LeetCode test cases because that has not been confirmed here.

## 11. Key Learnings

- I should understand the input constraints before designing an algorithm.
- I must not assume that an array contains only positive numbers.
- Sorting is inappropriate when the original order determines which subarrays exist.
- A subarray is contiguous, while a subsequence does not need to be contiguous.
- I should not terminate a loop early unless the condition is logically valid for every allowed input.
- Negative numbers, zeros, and other edge cases can expose incorrect assumptions.
- I should establish correctness before focusing on optimisation.
- Compilation mistakes and logical mistakes are separate problems, and both provide useful lessons.

## 12. Future Optimisation

The optimal approach uses a Prefix Sum and a HashMap. It can achieve `O(n)` expected time complexity with `O(n)` auxiliary space.

I am not including that implementation yet because I want to understand and document it separately after learning the approach.
