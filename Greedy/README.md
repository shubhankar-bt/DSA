# Greedy choices

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**Can I justify a choice that keeps every useful future option open?**

## First idea

In Jump Game, remember the farthest reachable index. Every position up to it is reachable because shorter jumps are allowed.

**Walk through it**

For `[3,2,1,0,4]`, the farthest index stays 3. Index 4 is unreachable.

**Check yourself**

Explain why a discarded option cannot improve the result. Jump Game runs in O(n) time with O(1) extra space.

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
int farthest = 0;
for (int i = 0; i < nums.length; i++) {
    if (i > farthest) return false;
    farthest = Math.max(farthest, i + nums[i]);
}
return true;
```

</details>

## Practice next

- [55. Jump Game](https://leetcode.com/problems/jump-game/)
- [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/)
- [435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/)
- [763. Partition Labels](https://leetcode.com/problems/partition-labels/)
- [134. Gas Station](https://leetcode.com/problems/gas-station/)

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
