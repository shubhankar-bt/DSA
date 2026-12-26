# Bit manipulation

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**Which bits cancel or change independently?**

## First idea

XOR with the same number twice restores the original value. Use a mask to inspect a single bit.

**Walk through it**

In `[4,1,2,1,2]`, both pairs cancel under XOR and 4 remains.

**Check yourself**

Check how often each number appears. For Java unsigned right shifts use `>>>`. A single XOR pass costs O(n) time and O(1) space.

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
int unique = 0;
for (int x : nums) unique ^= x;
return unique;
```

</details>

## Practice next

- [136. Single Number](https://leetcode.com/problems/single-number/)
- [191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/)
- [338. Counting Bits](https://leetcode.com/problems/counting-bits/)
- [268. Missing Number](https://leetcode.com/problems/missing-number/)
- [190. Reverse Bits](https://leetcode.com/problems/reverse-bits/)

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
