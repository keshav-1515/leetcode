# 3. Longest Substring Without Repeating Characters

## What the problem is asking

Find the length of the longest **continuous** part of the string that contains no repeated character.

The word **substring** matters: its characters must be next to each other in the original string.

## The idea to remember before an interview

Use a sliding window that always contains unique characters:

- `start` is the left side of the window.
- `end` moves through the string one character at a time.
- `lastSeen[ch]` remembers the position immediately after the previous occurrence of `ch`.

When the character at `end` is repeated inside the current window, move `start` to the position after that character's previous occurrence.

The rule worth memorizing is:

> Expand right, jump left past a duplicate, and never move left backward.

That rule becomes this line:

```java
start = Math.max(start, lastSeen[ch]);
```

## Why indices are stored as `index + 1`

Every entry in `lastSeen` initially contains `0`. Storing `index + 1` gives `0` the useful meaning "not seen yet" and also gives us the exact next position for `start`.

For example, if `b` was previously at index `1`, `lastSeen['b']` stores `2`. When another `b` appears, the new window must begin at index `2` or later.

## Walkthrough: `abba`

| `end` | Character | Previous position + 1 | New `start` | Current window | Longest |
|---:|:---:|---:|---:|:---:|---:|
| 0 | `a` | 0 | 0 | `a` | 1 |
| 1 | `b` | 0 | 0 | `ab` | 2 |
| 2 | `b` | 2 | 2 | `b` | 2 |
| 3 | `a` | 1 | 2 | `ba` | 2 |

At the final `a`, its old position is already outside the current window. `Math.max(start, lastSeen[ch])` keeps `start` at `2`. Without `Math.max`, `start` would move backward to `1`, incorrectly creating the window `bba`.

## How the code works

For every character:

1. Move `start` forward if the character is duplicated inside the window.
2. Calculate the window length with `end - start + 1`.
3. Update the longest length.
4. Record the character's latest position as `end + 1`.

## Complexity

- Time: `O(n)` because `end` visits every character once and `start` only moves forward.
- Space: `O(1)` because the fixed-size array stores positions for ASCII characters.

## Quick recall

```text
Window has unique characters.
See a duplicate -> jump start after its old position.
start never moves backward.
Answer = maximum of end - start + 1.
```
