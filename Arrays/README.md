# Arrays and strings

[Home](../README.md) · [Tracker](../TRACKER.md)

## Three ways to read “contiguous”

| What does the question want? | Pattern | First question |
|---|---|---|
| Best sum of a non-empty subarray, negatives allowed | [Kadane · LC 53](Kadane/README.md) | Start fresh here or extend? |
| Count subarrays with sum k, negatives allowed | [Prefix sums · LC 560](Hashing-Prefix-Sum/README.md) | How often did the needed earlier sum occur? |
| Fixed length or a window I can shrink predictably | [Sliding window · LC 3, 567, 76](Sliding-Window/README.md) | Do I measure before or after shrinking? |

Try `[4,-3,2]` with target 3. Discarding 4 because the sum is too large loses the valid full array. A negative value can bring the sum back down.

## Other clues

- [Two pointers](Two-Pointers/README.md) for opposite ends, sorted pairs, writing a valid prefix and merging from the back.
- [Binary search](Binary-Search/README.md) when a comparison rules out half the candidates. In Koko the candidates are speeds.
- [Hashing](Hashing-Prefix-Sum/README.md) for finding a complement, grouping anagrams or counting occurrences.

For an interview warm-up, explain LC 53 on all-negative input and rotate six elements right by eight places from [LC 189](Two-Pointers/README.md).
