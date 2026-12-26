# Backtracking

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**Do I need to generate choices and undo each one?**

## First idea

Define a partial answer. Choose one valid option, recurse and undo it before trying the next option.

**Walk through it**

Subsets of `[1,2]` in one DFS order are `[]`, `[1]`, `[1,2]`, `[2]`. After recording `[1,2]`, remove 2, then 1, before choosing 2 alone.

**Check yourself**

Save a copy of the path. Reusing the same mutable list changes earlier results. Copying all subsets takes O(n × 2ⁿ) total time.

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// Inside a subsets helper
result.add(new ArrayList<>(path));
for (int i = start; i < nums.length; i++) {
    path.add(nums[i]);
    search(i + 1, nums, path, result);
    path.remove(path.size() - 1);
}
```

</details>

## Practice next

- [78. Subsets](https://leetcode.com/problems/subsets/)
- [46. Permutations](https://leetcode.com/problems/permutations/)
- [39. Combination Sum](https://leetcode.com/problems/combination-sum/)
- [40. Combination Sum II](https://leetcode.com/problems/combination-sum-ii/)
- [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/)
- [79. Word Search](https://leetcode.com/problems/word-search/)
- [51. N-Queens](https://leetcode.com/problems/n-queens/)

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
