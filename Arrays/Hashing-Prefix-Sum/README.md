# Hashing and prefix sums

[All arrays](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**What does each key mean, and what should its value store?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Which key makes `eat` and `tea` share a list while keeping the originals? | [Add code](49.%20Group%20Anagrams.java) |
| [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | How can you recognise the start of a sequence in O(1) expected time? | [Add code](128.%20Longest%20Consecutive%20Sequence.java) |
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | What guarantee lets you return the most frequent value? | [Add code](169.%20Majority%20Element.java) |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | After counting, how can you avoid sorting every key? | [Add code](347.%20Top%20K%20Frequent%20Elements.java) |
| [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | What does `freq.get(sum - k)` count? | [Add code](560.%20Subarray%20Sum%20Equals%20K.java) |

<details>
<summary>Check your answers by problem</summary>

- **LC 49** — Sort a copy of the letters into a key. Append the original string with `computeIfAbsent`.
- **LC 128** — Start when `num - 1` is absent. If length starts at one, test `current + 1` next.
- **LC 169** — A value occurring more than half the time is guaranteed. Without that guarantee verify the count.
- **LC 347** — Keep a min-heap of k keys ordered by frequency, or use buckets indexed by frequency.
- **LC 560** — It counts earlier prefixes that make a subarray ending here sum to k. Each occurrence yields one valid start.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Use a set for existence. Use a map for a count, an index or a group. For subarray sums, subtract an earlier prefix from the current prefix.

**Walk through it**

LC 560 on `[1,-1,1]`, k = 1. Start with zero seen once. The first 1 finds one zero. After -1, zero has appeared twice. The last 1 finds both zeros. Total = 3.

**Check yourself**

Look up `sum - k` before inserting the current prefix. Otherwise k = 0 counts an empty subarray. Expected O(n) time and O(n) space for this frequency map.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
Map<Integer, Integer> freq = new HashMap<>();
freq.put(0, 1);
int sum = 0, count = 0;
for (int x : nums) {
    sum += x;
    count += freq.getOrDefault(sum - k, 0);
    freq.merge(sum, 1, Integer::sum);
}
```

</details>

## Practice next

- [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/)
- [525. Contiguous Array](https://leetcode.com/problems/contiguous-array/)
- [974. Subarray Sums Divisible by K](https://leetcode.com/problems/subarray-sums-divisible-by-k/)
- [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/)
- [697. Degree of an Array](https://leetcode.com/problems/degree-of-an-array/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
