# Kadane’s algorithm

[All arrays](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**What is the best non-empty sum that ends at this exact index?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | What happens if every number is negative? | [Add code](53.%20Maximum%20Subarray.java) |

<details>
<summary>Check your answers by problem</summary>

- **LC 53** — Keep the largest single element when all values are negative. The problem requires a non-empty answer.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

At each number, either start again here or extend the previous sum. Track the best value seen anywhere separately.

**Walk through it**

For `[-3,-2,-2]`, the best sums ending at each position are `-3, -2, -2`. The answer is -2. Initializing the global answer to zero would allow an empty subarray.

**Check yourself**

If both variables start at `nums[0]`, begin the loop at index 1. Ask whether an empty subarray is allowed. O(n) time and O(1) space.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
int ending = nums[0], best = nums[0];
for (int i = 1; i < nums.length; i++) {
    ending = Math.max(nums[i], ending + nums[i]);
    best = Math.max(best, ending);
}
return best;
```

</details>

## Practice next

- [152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/)
- [918. Maximum Sum Circular Subarray](https://leetcode.com/problems/maximum-sum-circular-subarray/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
