# Heap and priority queue

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**Which candidate should be easiest to remove?**

## First idea

For the k largest values, keep a min-heap of size at most k. Its smallest item is the first to leave when a better value appears.

**Walk through it**

With `[4,1,7]` and k = 2, adding 7 forces out 1. The remaining values are 4 and 7, so `peek()` gives the second largest, 4.

**Check yourself**

Ask whether duplicates count. Java PriorityQueue iteration has no sorted-order guarantee. This method takes O(n log(k + 1)) time and O(k) space. Revisit [LC 347](../Arrays/Hashing-Prefix-Sum/README.md) with a frequency comparator.

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
PriorityQueue<Integer> heap = new PriorityQueue<>();
for (int value : nums) {
    heap.offer(value);
    if (heap.size() > k) heap.poll();
}
return heap.peek();
```

</details>

## Practice next

- [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/)
- [973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/)
- [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/)
- [621. Task Scheduler](https://leetcode.com/problems/task-scheduler/)
- [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
