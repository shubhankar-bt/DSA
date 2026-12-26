# Dynamic programming

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**Do different choices lead to the same remaining problem?**

## First idea

Describe one state in words. Write its base case, choices and recurrence. Cache repeated answers before trying to reduce memory.

**Walk through it**

House Robber on `[2,7,9]`. Best totals after each house are 2, 7 and 11. At the last house compare skipping it (7) with taking it alongside the first (9 + 2).

**Check yourself**

Begin with one-dimensional examples when ready. For non-negative house amounts the rolling version takes O(n) time and O(1) space.

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
int twoBack = 0, oneBack = 0;
for (int money : nums) {
    int best = Math.max(oneBack, twoBack + money);
    twoBack = oneBack;
    oneBack = best;
}
return oneBack;
```

</details>

## Practice next

- [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/)
- [198. House Robber](https://leetcode.com/problems/house-robber/)
- [213. House Robber II](https://leetcode.com/problems/house-robber-ii/)
- [322. Coin Change](https://leetcode.com/problems/coin-change/)
- [300. Longest Increasing Subsequence](https://leetcode.com/problems/longest-increasing-subsequence/)
- [1143. Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/)
- [416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/)
- [62. Unique Paths](https://leetcode.com/problems/unique-paths/)
- [64. Minimum Path Sum](https://leetcode.com/problems/minimum-path-sum/)
- [72. Edit Distance](https://leetcode.com/problems/edit-distance/)
- [139. Word Break](https://leetcode.com/problems/word-break/)

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
