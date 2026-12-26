# Binary search

[All arrays](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**Which half can I safely discard, and can mid still be the answer?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | If the right half is sorted, can the target equal `nums[high]`? | [Add code](33.%20Search%20in%20Rotated%20Sorted%20Array.java) |
| [34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | After finding a match, which side can contain an earlier match? | [Code](34.%20Find%20First%20and%20Last%20Position%20of%20Element%20in%20Sorted%20Array.java) |
| [74. Search a 2D Matrix](https://leetcode.com/problems/search-a-2d-matrix/) | How do you convert a flat index to a row and column? | [Add code](74.%20Search%20a%202D%20Matrix.java) |
| [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Where is the minimum saved before you discard mid? | [Code](153.%20Find%20Minimum%20in%20Rotated%20Sorted%20Array.java) |
| [704. Binary Search](https://leetcode.com/problems/binary-search/) | When only one candidate remains, does your loop still run? | [Add code](704.%20Binary%20Search.java) |
| [875. Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Why does a feasible speed send you left? Try `[3,6,7,11]` with 8 hours. | [Add code](875.%20Koko%20Eating%20Bananas.java) |

<details>
<summary>Check your answers by problem</summary>

- **LC 33** — Yes. After checking mid, use `nums[mid] < target && target <= nums[high]` for the sorted right half.
- **LC 34** — Save the index and search left. Reset both bounds before searching right for the last occurrence.
- **LC 74** — Use `mid / cols` and `mid % cols` when the rows form one globally sorted sequence.
- **LC 153** — The running minimum already includes `nums[mid]` before `high` moves.
- **LC 704** — With inclusive bounds, `low <= high` checks the last candidate.
- **LC 875** — A feasible speed may have a slower feasible neighbour. Speed 4 needs 8 hours. Speed 3 needs 10.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Choose the search space first. It might be an index, the first occurrence, or a feasible speed. When discarding a valid candidate, save it first.

**Walk through it**

LC 153 on `[4,5,1,2,3]` gives `mid = 2`. Your code saves 1 in `min`, so `high = mid - 1` is safe. Without a separate minimum, keep `high = mid` and loop while `low < high`.

**Check yourself**

In LC 33, test whether the target lies inside the sorted half. Compare both endpoints. Exact searches cost O(log n). Koko checks n piles at each speed, so it costs O(n log M) for maximum pile M, with O(1) space.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// LC 875, inside the speed search
long hours = 0;
for (int pile : piles) {
    hours += (pile + (long) mid - 1) / mid;
}
if (hours <= h) {
    answer = mid;
    high = mid - 1;
} else {
    low = mid + 1;
}
```

</details>

## Practice next

- [162. Find Peak Element](https://leetcode.com/problems/find-peak-element/)
- [540. Single Element in a Sorted Array](https://leetcode.com/problems/single-element-in-a-sorted-array/)
- [1011. Capacity To Ship Packages Within D Days](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/)
- [4. Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
