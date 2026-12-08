# LeetCode 11 — Container With Most Water

- Difficulty: Medium
- Language: Java
- Initial Approach: Brute Force
- Optimised Approach: Two Pointers
- Concepts: Arrays, Nested Loops, Greedy Approach, Search Space Reduction and Time Complexity

## 1. Understanding the Problem

The input is an array named `height`. Each value represents the height of a vertical line, and the index represents that line's horizontal position.

I must choose two lines that can act as the left and right sides of a container. The x-axis forms the bottom. My goal is to find the pair that can hold the most water.

The amount of water depends on two factors:

- **Distance between the lines:** Lines that are farther apart give the container more width.
- **Minimum of the two heights:** Water can rise only as high as the shorter line.

The taller line cannot determine the water level because water would spill over the shorter line first. For example, if one side has height 4 and the other has height 10, the water level is limited to 4.

For lines at indices `i` and `j`:

```text
Area = (j - i) × min(height[i], height[j])
```

Here, `j - i` is the width and `min(height[i], height[j])` is the usable height.

For example, suppose I select index 1 with height 7 and index 4 with height 8:

```text
Width = 4 - 1 = 3
Minimum Height = min(7, 8) = 7
Area = 3 × 7 = 21
```

The taller line has height 8, but the container can hold water only up to height 7.

## 2. My Initial Thought Process

My first idea was to calculate the area of every possible container and keep the largest result. I did not yet use the Two Pointer optimisation.

My approach was:

1. Find the length of the input array.
2. Select the first height using the outer loop.
3. Compare it with every remaining height using the inner loop.
4. Find the minimum height between the two selected elements.
5. Calculate the distance between their indices.
6. Multiply the minimum height by the distance.
7. Compare the calculated area with the previously stored maximum area.
8. Return the maximum area after checking every possible pair.

This approach is logically correct because it checks every pair that could form a container. Since the best pair must be somewhere among all possible pairs, checking all of them guarantees that I eventually calculate the maximum area. The problem is not the formula or the result; the problem is how much work is required.

## 3. My Original Java Code

This is the first solution I developed:

```java
class Solution {
    public int maxArea(int[] height) {
        int len = height.length;
        int max = -99;
        for(int i=0;i<len;i++)
        {
            for(int j=i;j<len;j++)
            {
                int min=0;
                if(height[i] < height[j])
                {
                    min = height[i];
                }
                else min = height[j];
                int ind = j-i;
                if(max<ind*min)
                {
                    max = ind*min;
                }
            }
        }
        return max;
        
    }
}
```

The important variables are:

| Variable | Purpose |
| --- | --- |
| `len` | Stores the number of elements in `height`. It is used as the loop limit. |
| `max` | Stores the largest area found so far. |
| `i` | Represents the index of the first selected line. |
| `j` | Represents the index of the second selected line. |
| `min` | Stores the shorter height of the two selected lines because that height limits the water level. |
| `ind` | Stores the distance between the selected indices, `j - i`, which is the container width. |

The original source is also preserved in [`Brute Force/Solution.java`](Brute%20Force/Solution.java).

## 4. Why My Original Code Caused Time Limit Exceeded

My mathematical logic was correct, but my algorithm was inefficient. The main problem was the nested loops:

```java
for(int i=0;i<len;i++)
{
    for(int j=i;j<len;j++)
```

For each value of `i`, the inner loop checks every index from `i` to the end. This means the code calculates the area for every possible pair. It also performs unnecessary self-comparisons such as `i = 0, j = 0`, where the width and area are both zero.

The total number of iterations is:

```text
n + (n - 1) + (n - 2) + ... + 1

= n(n + 1) / 2
```

Therefore:

- Time Complexity: **O(n²)**
- Auxiliary Space Complexity: **O(1)**

For an array containing 100,000 elements:

```text
100,000 × 100,001 / 2
= 5,000,050,000 iterations
```

That is approximately 5 billion inner-loop iterations. Each iteration also finds a minimum, calculates a width and area, and compares the result with `max`. This amount of work is too large for a normal online-judge time limit, so large inputs can cause Time Limit Exceeded (TLE).

Some small code improvements are possible:

- Initialise `max = 0` instead of `max = -99` because an area cannot be negative.
- Start the inner loop from `j = i + 1` so that a line is not compared with itself.
- Use `Math.min()` and `Math.max()` to make the code shorter and clearer.

These changes remove a little unnecessary work, but they do not change the number of meaningful pairs. The algorithm still checks roughly `n² / 2` pairs, so its overall time complexity remains **O(n²)**.

## 5. How I Moved from Brute Force to Two Pointers

After learning the Two Pointer approach, I can understand and re-derive it from the same formula used in my brute-force solution:

```text
Area = Width × Minimum Height
```

The reasoning is:

1. I want to maximise the area.
2. The area depends on both the width and the minimum height.
3. Starting with one pointer at each end gives the maximum possible width.
4. Whenever either pointer moves inward, the width decreases.
5. To compensate for that smaller width, I need at least the possibility of increasing the minimum height.
6. The shorter line is the limiting factor because it decides the current water level.
7. If I keep the shorter line fixed and move only the taller pointer inward, the width decreases while the minimum height cannot become greater than the fixed shorter height.
8. Moving the shorter pointer removes that limiting boundary and gives me a possibility of finding a taller line, which may increase the minimum height enough to produce a larger area.

This reasoning removes many comparisons from the brute-force search. Instead of calculating every pair, I calculate the current outside pair and mathematically eliminate one boundary from further consideration. Each step reduces the remaining search space by one index.

This is also a **greedy choice**: at each step, I immediately discard the shorter current boundary. The choice is safe because the proof in Section 7 shows that no closer pair using that boundary can improve on the area already recorded.

## 6. How the Pointer Movement Condition Was Derived

The pointer movement condition is:

```java
if (height[i] < height[j]) {
    i++;
} else {
    j--;
}
```

This condition does not need to be memorised. It follows from asking: **which current line prevents the water level from being higher?**

Consider:

```text
height = [2, 7, 4, 5, 8]

Index:    0  1  2  3  4
          ↑           ↑
          i           j
```

The initial calculation is:

```text
Width = 4
Minimum Height = 2
Area = 4 × 2 = 8
```

The left line is shorter, so height 2 limits the container.

### Case 1: Moving the Taller Pointer

Suppose I move the taller right pointer inward and keep the shorter left line:

```text
height = [2, 7, 4, 5, 8]
          ↑        ↑
          i        j
```

The calculation becomes:

```text
Width = 3
Minimum Height = 2
Area = 3 × 2 = 6
```

The area decreases because the width changed from 4 to 3, but the fixed left line still limits the height to 2.

Even an extremely tall new right line cannot help:

```text
height = [2, 7, 4, 1000, 8]
```

The result would still be:

```text
Area = 3 × min(2, 1000)
Area = 3 × 2
Area = 6
```

No matter how tall the new right-side line is, the shorter left line still restricts the water level. Therefore, no container that keeps this left boundary and uses a closer right boundary can beat the area already calculated for the widest pairing of that left boundary.

### Case 2: Moving the Shorter Pointer

Return to the original example and move the shorter left pointer inward:

```text
height = [2, 7, 4, 5, 8]
             ↑        ↑
             i        j
```

Now:

```text
Width = 3
Minimum Height = 7
Area = 3 × 7 = 21
```

The width decreased from 4 to 3, but the limiting height increased from 2 to 7. That increase was large enough to raise the area from 8 to 21.

| Pointer moved | Effect on width | Effect on minimum height | Possibility of finding a larger area |
| --- | --- | --- | --- |
| Taller pointer | Decreases | Cannot rise above the fixed shorter height | No, not for the remaining pairs that keep the shorter boundary |
| Shorter pointer | Decreases | May increase if a taller new line is found | Yes, although it is not guaranteed |

> **We move the shorter pointer not because it guarantees a larger area, but because keeping it fixed cannot produce a larger area among the remaining pairs that use that boundary.**

When both heights are equal, either pointer can be moved safely. Both lines limit the current water level equally. Keeping either one fixed while moving the other inward produces a smaller width and a minimum height no greater than the fixed height. The supplied optimised code moves the right pointer in this case because the equality goes to the `else` branch.

## 7. Mathematical Proof of the Two Pointer Condition

Assume:

```text
height[i] ≤ height[j]
```

Because the left line is shorter or equal, the current area is:

```text
A = (j - i) × height[i]
```

Now suppose I keep the left pointer fixed and move the right pointer to an index `p`, where:

```text
i < p < j
```

The new area is:

```text
New Area = (p - i) × min(height[i], height[p])
```

Two facts are true:

- `p - i < j - i`, so the new width is smaller.
- `min(height[i], height[p]) ≤ height[i]`, so the new usable height cannot be greater than the fixed left height.

Both factors in the new area are no greater than the corresponding factors in the current area, and the width is strictly smaller. Therefore:

```text
New Area ≤ A
```

After recording `A`, I can safely eliminate index `i`. No unseen pair that keeps `i` and chooses a closer right line can produce a larger area.

The same reasoning applies in reverse when `height[j] < height[i]`. If the right boundary is shorter, keeping it fixed and moving the left boundary inward only reduces the width without allowing the minimum height to exceed `height[j]`. I can therefore eliminate `j`.

This guarantees that the algorithm does not miss the maximum. At every step, it removes only a boundary whose best possible pairing within the current search space has already been checked. If that boundary belongs to a maximum-area pair, its widest remaining pairing is at least as good as every closer pairing using that boundary, and that widest pairing has just been recorded. Repeating this safe elimination eventually checks enough selected pairs to preserve the global maximum.

## 8. Optimised Java Code

```java
class Solution {
    public int maxArea(int[] height) {
        int len = height.length;
        int max = 0;

        int i = 0;
        int j = len - 1;

        while (i < j) {
            int min = Math.min(height[i], height[j]);
            int ind = j - i;

            max = Math.max(max, ind * min);

            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        return max;
    }
}
```

Step by step:

1. `len` stores the number of heights.
2. `max` starts at 0 because a container area cannot be negative.
3. `i` starts at 0, the first valid index, so it represents the leftmost line.
4. `j` starts at `len - 1`, the last valid index, so it represents the rightmost line. Together, these two lines give the maximum initial width.
5. `while (i < j)` runs only while the pointers represent two different lines. If `i == j`, there is only one line and the width is zero.
6. `Math.min(height[i], height[j])` returns the smaller of the two heights. This is the water level the current container can support.
7. `ind = j - i` calculates the current width.
8. `Math.max(max, ind * min)` returns the larger of the previous maximum and the current area, then stores that value in `max`.
9. The area is calculated **before** moving a pointer because the current pair must be evaluated before one of its boundaries is removed from the search.
10. If the left line is shorter, `i++` removes the limiting left boundary. Otherwise, `j--` removes the limiting right boundary. On equal heights, the code safely moves `j`.
11. When the pointers meet, every necessary elimination has been made and `max` contains the largest area found, so the method returns `max`.

The optimised source is also preserved in [`Two Pointers/Solution.java`](Two%20Pointers/Solution.java).

## 9. Complete Dry Run

Use the standard example:

```text
height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
```

| Iteration | `i` | `j` | `height[i]` | `height[j]` | Width | Minimum Height | Current Area | Maximum Area | Pointer Movement | Reason for Pointer Movement |
| ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | ---: | --- | --- |
| 1 | 0 | 8 | 1 | 7 | 8 | 1 | 8 | 8 | `i++` | Left height 1 is shorter and limits the water level. |
| 2 | 1 | 8 | 8 | 7 | 7 | 7 | 49 | 49 | `j--` | Right height 7 is shorter and limits the water level. |
| 3 | 1 | 7 | 8 | 3 | 6 | 3 | 18 | 49 | `j--` | Right height 3 is shorter. |
| 4 | 1 | 6 | 8 | 8 | 5 | 8 | 40 | 49 | `j--` | Heights are equal; either pointer is safe, and the code's `else` moves `j`. |
| 5 | 1 | 5 | 8 | 4 | 4 | 4 | 16 | 49 | `j--` | Right height 4 is shorter. |
| 6 | 1 | 4 | 8 | 5 | 3 | 5 | 15 | 49 | `j--` | Right height 5 is shorter. |
| 7 | 1 | 3 | 8 | 2 | 2 | 2 | 4 | 49 | `j--` | Right height 2 is shorter. |
| 8 | 1 | 2 | 8 | 6 | 1 | 6 | 6 | 49 | `j--` | Right height 6 is shorter. |

After iteration 8, `j` becomes 1. Now `i == j`, so `i < j` is false and the loop stops.

```text
Final output = 49
```

The maximum comes from indices 1 and 8:

```text
Width = 8 - 1 = 7
Minimum Height = min(8, 7) = 7
Area = 7 × 7 = 49
```

## 10. Time and Space Complexity of the Optimised Approach

During every iteration, exactly one of the following happens:

- The left pointer increases by one, or
- The right pointer decreases by one.

Therefore, the distance between the pointers decreases by exactly one during each iteration. The initial distance is `n - 1`, so the algorithm performs exactly `n - 1` iterations for an input of length `n`.

It does not create another array, list, map, or other data structure. It uses only a fixed number of integer variables regardless of the input size.

- Time Complexity: **O(n)**
- Auxiliary Space Complexity: **O(1)**

## 11. Comparison Between Both Approaches

| Feature | Brute Force | Two Pointers |
|---|---|---|
| Time Complexity | O(n²) | O(n) |
| Auxiliary Space Complexity | O(1) | O(1) |
| Loop Structure | Nested loops | Single while loop |
| Pair Selection | Every possible pair | Selected pairs |
| Unnecessary Comparisons | Yes | Eliminated |
| Iterations for 100,000 elements | 5,000,050,000 | 99,999 |
| Suitable for Large Inputs | No | Yes |

The mathematical formula remains unchanged:

```text
Area = Width × Minimum Height
```

The actual optimisation is in **how the pairs are selected**. Brute force checks every pair. Two Pointers uses the limiting height and a proof to remove pairs that cannot improve the answer.

## 12. How to Identify the Two Pointer Technique in Future Problems

When I see a similar problem, I should ask:

- Am I comparing pairs of elements?
- Am I using nested loops?
- Can I start from opposite ends?
- What factors determine the result?
- Which factor limits the result?
- Can I mathematically prove that some comparisons are unnecessary?
- Can I eliminate those comparisons without missing the correct answer?

This is an example of **search space reduction**. The search space is the set of all pairs that might need to be checked. Brute force keeps the complete search space. The Two Pointer proof shows that after evaluating one pair, every remaining pair using the current shorter boundary can be discarded. The search space becomes smaller after each step.

Not every nested-loop problem can be solved using Two Pointers. I need a valid mathematical reason for eliminating comparisons. Without such a proof, skipping pairs could skip the correct answer.

## 13. Important Interview Questions and Answers

### 1. Why does the brute-force solution cause TLE?

It checks about `n² / 2` pairs. For 100,000 elements, the original loops run 5,000,050,000 times, which is too much work for typical time limits.

### 2. Why do we use the minimum height?

Water spills over the shorter line, so the shorter line determines the maximum water level.

### 3. Why do the pointers start from opposite ends?

The opposite ends give the maximum possible initial width. Any pointer movement after that reduces the width.

### 4. Why do we move the shorter pointer?

The shorter line limits the current height. Keeping it while reducing the width cannot improve the area, while replacing it gives a possibility of finding a larger minimum height.

### 5. What happens if we move the taller pointer?

The width decreases, but the fixed shorter line still limits the height. Therefore, the new area cannot be larger than the current area for that shorter boundary.

### 6. What happens if both heights are equal?

Either pointer can be moved safely. The implementation moves the right pointer because equality enters the `else` branch.

### 7. Does moving the shorter pointer always increase the area?

No. It only creates the possibility of a higher minimum height. The width always decreases, so the next area may be smaller, equal, or larger.

### 8. How can we prove that the algorithm does not miss the maximum area?

For a fixed shorter boundary, every closer opposite boundary has a smaller width and a usable height no greater than that fixed shorter height. Its area cannot beat the area just checked, so eliminating that boundary is safe.

### 9. Why is the time complexity O(n)?

One pointer moves inward during every iteration. The gap starts at `n - 1` and decreases by one, so there are `n - 1` iterations.

### 10. Why is the auxiliary space complexity O(1)?

The algorithm uses only a fixed number of integer variables and no extra data structure whose size grows with the input.

### 11. What is search space reduction?

It means using a valid rule or proof to remove candidate answers that cannot be better, so they do not need to be checked.

### 12. What is the difference between the brute-force and optimised approaches?

Both use the same area formula. Brute force checks every possible pair, while Two Pointers checks selected pairs and safely eliminates the rest using the shorter-boundary proof.

## 14. Quick Revision Before Interview

- **Problem objective:** Choose two lines that hold the maximum amount of water.
- **Area formula:** `(j - i) × min(height[i], height[j])`.
- **Original approach:** Use nested loops to calculate every possible pair.
- **Reason for TLE:** The original loops run `n(n + 1) / 2` times, giving **O(n²)** time.
- **Optimised approach:** Start at both ends, calculate the area, and move one pointer inward.
- **Pointer movement condition:** Move `i` when `height[i] < height[j]`; otherwise move `j`.
- **Reason behind the condition:** The shorter height limits the area. Keeping it and reducing the width cannot produce a better area for that fixed boundary.
- **Important caution:** Moving the shorter pointer does not guarantee that the next area is larger; it is the only move that leaves a possibility of improvement.
- **Optimised complexity:** **O(n)** time and **O(1)** auxiliary space.
- **Important mathematical observation:** For a fixed shorter line, every closer opposite line has a smaller width and a minimum height no greater than the fixed line, so those pairs can be eliminated safely.

### Learning flow

```text
Understand the problem
        ↓
Derive the area formula
        ↓
Develop brute-force solution
        ↓
Identify O(n²) bottleneck
        ↓
Start with maximum possible width
        ↓
Identify the shorter height as the limiting factor
        ↓
Prove which comparisons are unnecessary
        ↓
Apply Two Pointers
        ↓
Achieve O(n) time complexity
```

