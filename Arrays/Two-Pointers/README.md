# Two pointers and in-place arrays

[All arrays](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**Which part of the array is already correct?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [1. Two Sum](https://leetcode.com/problems/two-sum/) | Which earlier number completes this pair? How do you keep original indices? | [Add code](1.%20Two%20Sum.java) |
| [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Why can the shorter wall be discarded? | [Add code](11.%20Container%20With%20Most%20Water.java) |
| [15. 3Sum](https://leetcode.com/problems/3sum/) | After fixing one number, where must duplicates be skipped? | [Add code](15.%203Sum.java) |
| [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) | If `i` is the last unique index, what length do you return? | [Code](In-Place-Modification/26.%20Remove%20Duplicates%20from%20Sorted%20Array) |
| [27. Remove Element](https://leetcode.com/problems/remove-element/) | Which values are allowed to advance the write pointer? | [Code](In-Place-Modification/27.%20Remove%20Element) |
| [80. Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/) | Why compare the next value with `nums[write - 2]`? | [Code](In-Place-Modification/80.%20Remove%20Duplicates%20from%20Sorted%20Array%20II) |
| [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Which end has empty space so that unread values stay safe? | [Code](In-Place-Modification/88.%20Merge%20Sorted%20Array) |
| [189. Rotate Array](https://leetcode.com/problems/rotate-array/) | For `[1,2,3,4,5,6]` and k = 8, which three ranges reverse? Expect `[5,6,1,2,3,4]`. | [Add code](In-Place-Modification/189.%20Rotate%20Array.java) |
| [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | How can non-zero elements keep their relative order? | [Code](In-Place-Modification/283.%20Move%20Zeroes) |

<details>
<summary>Check your answers by problem</summary>

- **LC 1** — Look up `target - x` before saving the current index. That keeps the two indices distinct.
- **LC 11** — The shorter wall caps the height. Keeping it while decreasing width cannot improve the area.
- **LC 15** — Sort, skip repeated anchors, then skip repeated left and right values after recording a triple.
- **LC 26** — Return `i + 1` for a non-empty array. Handle length zero separately if allowed.
- **LC 27** — Only a value different from the removal target gets copied and advances the writer.
- **LC 80** — The accepted prefix is sorted. Matching the value two slots back would create a third copy.
- **LC 88** — Fill from the back with the larger remaining value. Copy any leftover values from the second array.
- **LC 189** — For n = 6, k becomes 2. Reverse indices 0–5, 0–1, then 2–5.
- **LC 283** — Scan left to right, swapping each non-zero with the earliest available write slot.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

For sorted pairs, discard one end only when you can explain why it cannot work. For in-place edits, read every element and move the write index only when you keep one.

**Walk through it**

LC 80 on `[1,1,1,2]` starts with two accepted values. The third 1 matches the value two places behind the write index, so skip it. The 2 differs, so write it at index 2. Return length 3.

**Check yourself**

In LC 26, `i` is the last accepted index. In LC 80, `i` is the next free index. That explains `i + 1` versus `i`. Both scans are O(n) time and O(1) extra space.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
int write = 0;
for (int x : nums) {
    if (write < 2 || x != nums[write - 2]) {
        nums[write++] = x;
    }
}
return write;
```

</details>

For unsorted LC 1, a [complement map](../Hashing-Prefix-Sum/README.md) preserves original indices. Try LC 167 for the sorted variant.

## Practice next

- [75. Sort Colors](https://leetcode.com/problems/sort-colors/)
- [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
