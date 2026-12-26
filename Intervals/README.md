# Intervals

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**Should touching intervals merge?**

## First idea

For merging, sort by start and keep the largest end of the current group. Start a new group when a gap appears.

**Walk through it**

For closed intervals `[1,4]` and `[4,6]` merge into `[1,6]`. For meetings that end exactly when another starts, the room can often be reused.

**Check yourself**

Confirm endpoint rules. Sorting costs O(n log n). For the maximum number of compatible intervals, consider earliest finishing time.

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// Merge closed intervals, assuming non-empty input
Arrays.sort(a, Comparator.comparingInt(row -> row[0]));
int start = a[0][0], end = a[0][1];
for (int[] row : a) {
    if (row[0] > end) {
        result.add(new int[]{start, end});
        start = row[0];
    }
    end = Math.max(end, row[1]);
}
result.add(new int[]{start, end});
```

</details>

## Practice next

- [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/)
- [57. Insert Interval](https://leetcode.com/problems/insert-interval/)
- [435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/)
- [986. Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/)
- [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/) · may require Premium

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
