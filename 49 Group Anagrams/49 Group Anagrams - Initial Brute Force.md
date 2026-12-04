# LeetCode 49 — Group Anagrams

- **Difficulty:** Medium
- **Language:** Java
- **Approach:** Brute Force using Character Frequency
- **Topics:** Arrays, ArrayList, Strings, Character Frequency, and Nested Lists

> This document preserves my initial brute-force solution. It is logically correct, but it is not the optimised approach I plan to learn next.

## 1. Problem Statement

Given an array of strings, group together the words that are anagrams of one another. The groups may be returned in any order.

Two words are anagrams when they contain exactly the same characters with exactly the same frequencies, even if those characters appear in a different order.

For example:

```text
Input:  ["eat", "tea", "tan", "ate", "nat", "bat"]
Output: [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
```

`eat`, `tea`, and `ate` belong to one group because all three words contain one `a`, one `e`, and one `t`. Similarly, `tan` and `nat` contain the same characters with the same frequencies.

## 2. My Initial Thought Process

My first idea was to process one word at a time and search the remaining words for its anagrams.

I developed the logic in these steps:

1. First, I find the number of words in the given array.
2. I take the first word and calculate the frequency of every character in it.
3. I compare that frequency array with the frequency arrays of the remaining words.
4. If two frequency arrays are identical, I know that the words are anagrams.
5. I add every matching word to a separate group and remove it from the working list.
6. After checking all remaining words, I add the completed group to the nested result list.
7. I repeat this process until the working list becomes empty.

I chose character frequency because the order of characters does not matter for anagrams. For example, `eat` and `tea` have different character orders, but both have the same counts: one `a`, one `e`, and one `t`. Their frequency arrays are therefore identical.

This approach follows my original thinking directly: select one word, find all of its matching anagrams, remove the completed group, and continue with the remaining words.

## 3. Why I Used an ArrayList

### Arrays have a fixed size

A Java array has a fixed length after it is created. The original input is a `String[]`, so I cannot conveniently remove a word and reduce the array's size while grouping anagrams.

### ArrayList supports dynamic removal

An `ArrayList` can grow or shrink while the program runs. My algorithm repeatedly removes words after adding them to a group, so an `ArrayList` fits this approach better than a fixed-size array.

I converted the original array with:

```java
List<String> words = new ArrayList<>(Arrays.asList(strs));
```

`Arrays.asList(strs)` creates a list view backed by the array, but that list has a fixed size. Wrapping it in `new ArrayList<>(...)` creates a new, independently resizable list from which I can remove elements.

### List and ArrayList

`List` is an interface. It defines the operations expected from an ordered collection, such as `add`, `get`, `size`, and `remove`.

`ArrayList` is a class that implements the `List` interface. I declare variables using the general `List` type and create the actual objects using `ArrayList`:

```java
List<String> words = new ArrayList<>();
```

### Why the result is a nested list

Each anagram group contains multiple strings, so one group has the type `List<String>`. The final answer contains multiple groups, so its type is:

```java
List<List<String>>
```

The outer list stores all groups, and each inner list stores the words in one anagram group.

### Different ways of getting a size

- `strs.length` gives the number of elements in a Java array.
- `word.length()` gives the number of characters in a `String`.
- `words.size()` gives the number of elements currently stored in a collection such as an `ArrayList`.

The syntax differs because arrays use the `length` field, strings use the `length()` method, and collections use the `size()` method.

## 4. Character Frequency Method

The problem uses lowercase English letters, so I use an integer array of size 26. Each position represents one letter from `a` to `z`.

```java
int[] freq = new int[26];
```

Java characters have numeric values. Subtracting `'a'` from a lowercase character converts it into an index from 0 to 25:

- `'a' - 'a' = 0`
- `'e' - 'a' = 4`
- `'t' - 'a' = 19`

Therefore, this statement increases the count for the current character:

```java
freq[ch - 'a']++;
```

For the word `eat`, the values at indices 0, 4, and 19 become 1. The same positions become 1 for `tea` and `ate`, even though the letters appear in a different order.

Java arrays are objects, so using `freq1 == freq2` would only check whether both variables point to the same array object. I use:

```java
Arrays.equals(freq1, freq2)
```

`Arrays.equals()` compares the values at corresponding positions. If all 26 counts are equal, the two words contain the same letters with the same frequencies and are anagrams.

## 5. Improvement I Identified in My Approach

In my first version, the inner loop started at index 0. That meant the selected first word was compared with itself. This comparison is correct because a word always has the same frequency as itself, but it is unnecessary.

I improved that part by:

- adding the first word directly to the current group;
- starting the inner loop at index 1;
- comparing only the remaining words; and
- removing the first word after the inner loop finishes.

Both approaches can produce the correct grouping. Starting from index 1 avoids one unnecessary self-comparison during every outer iteration. It improves the implementation slightly, but it does not change the overall asymptotic time complexity.

The inner-loop index is incremented only when a word is not removed:

```java
if (Arrays.equals(freq1, freq2)) {
    group.add(current);
    words.remove(i);
} else {
    i++;
}
```

When `words.remove(i)` removes an element, every later element shifts one position to the left. The next unprocessed word is now at the same index `i`. If I incremented `i` immediately after removal, I would skip that word.

## 6. Dry Run

Input:

```text
["eat", "tea", "tan", "ate", "nat", "bat"]
```

| Iteration | Selected first word | Group formed | Remaining words |
|---:|:---:|:---|:---|
| 1 | `eat` | `["eat", "tea", "ate"]` | `["tan", "nat", "bat"]` |
| 2 | `tan` | `["tan", "nat"]` | `["bat"]` |
| 3 | `bat` | `["bat"]` | `[]` |

Final nested list:

```text
[["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
```

In the first iteration, I calculate the frequency of `eat`. The arrays for `tea` and `ate` match it, so I add those words to the first group and remove them from `words`. The frequency arrays for `tan`, `nat`, and `bat` do not match `eat`.

The same process then starts with `tan`, which matches `nat`. Finally, only `bat` remains, so it forms a group by itself.

## 7. Time and Space Complexity

Let:

- `n` be the number of words; and
- `k` be the maximum length of a word.

### Time complexity: `O(n² × (k + 1))`

The time complexity is high for several reasons:

- Each selected word may need to be compared with every remaining word.
- In the worst case, when no words are anagrams, the number of comparisons is approximately `n(n - 1) / 2`.
- Calculating a character frequency array takes up to `O(k)` time for a word.
- Comparing two fixed arrays of length 26 takes constant time, represented by the `+ 1` part of the expression.
- Removing an element from the middle of an `ArrayList` requires later elements to shift left, which can take `O(n)` time.

Starting the inner loop from index 1 avoids unnecessary self-comparisons, but it does not change the overall asymptotic complexity.

This approach is logically correct, but its repeated comparisons, repeated frequency calculations, and `ArrayList` shifts may cause Time Limit Exceeded for large inputs. I am not claiming whether this exact submission passed or failed without verifying it on LeetCode.

### Auxiliary space complexity: `O(n)` excluding the output

The working `ArrayList` contains up to `n` string references, so it requires `O(n)` auxiliary space. Each character-frequency array always contains 26 integers, so each one uses constant `O(1)` space. The nested result list is excluded because it is the required output.

## 8. Scope for Future Optimisation

I identified two approaches that can avoid repeatedly comparing every pair of words:

- **Sorting + HashMap:** `O(n × (1 + k log k))`
- **Character Frequency + HashMap:** `O(n × (k + 1))`

I am not implementing them here because I want this document to preserve my initial solution and thought process. I will learn and document the optimised approach separately.

## 9. Java Concepts Revised

While solving this problem, I revised:

- arrays;
- `ArrayList`;
- the `List` interface;
- nested lists;
- `while` loops;
- character manipulation;
- array comparison with `Arrays.equals()`;
- element removal;
- index shifting after removal; and
- time and space complexity analysis.

## 10. Final Java Solution

```java
import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<String> words = new ArrayList<>(Arrays.asList(strs));
        List<List<String>> result = new ArrayList<>();

        while (words.size() > 0) {

            String first = words.get(0);
            int[] freq1 = frequency(first);

            List<String> group = new ArrayList<>();
            group.add(first);

            int i = 1;

            while (i < words.size()) {

                String current = words.get(i);
                int[] freq2 = frequency(current);

                if (Arrays.equals(freq1, freq2)) {
                    group.add(current);
                    words.remove(i);
                } else {
                    i++;
                }
            }

            words.remove(0);
            result.add(group);
        }

        return result;
    }

    public int[] frequency(String word) {

        int[] freq = new int[26];

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            freq[ch - 'a']++;
        }

        return freq;
    }
}
```
