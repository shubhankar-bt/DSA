# Topological sort with Kahn’s algorithm

[All graphs](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**Which tasks can start immediately?**

## Try from memory

Choose a problem and answer aloud before opening the file.

| Problem | Recall question | File |
|---|---|---|
| [207. Course Schedule](https://leetcode.com/problems/course-schedule/) | When the queue empties, what tells you whether a cycle remains? | [Code](Kahn/207.%20Course%20Schedule) |
| [210. Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | When should you append to the ordering? What if processing stalls? | [Code](Kahn/210.%20Course%20Schedule%20II) |

<details>
<summary>Check your answers by problem</summary>

- **LC 207** — Success requires exactly V processed vertices. Otherwise some remaining dependencies form a cycle.
- **LC 210** — Append on dequeue. Return an empty ordering if fewer than V courses are processed.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

A pair `[a,b]` means b comes before a. Draw `b → a` and increment `indegree[a]`. Indegree counts unfinished prerequisites. Queue every zero, including isolated courses.

**Walk through it**

For `0 → 1`, `0 → 2`, `1 → 3`, `2 → 3`, initial counts are `[0,1,1,2]`. Processing 0 unlocks 1 and 2. The first of those reduces 3 to one prerequisite. The second unlocks 3.

**Check yourself**

An empty queue can mean success or a cycle. Compare processed count with V. With no prerequisites all V courses start ready. O(V + E) time and O(V + E) space including the graph.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
for (int i = 0; i < n; i++) {
    if (indegree[i] == 0) q.add(i);
}
while (!q.isEmpty()) {
    int u = q.poll();
    order[completed++] = u;
    for (int v : adj.get(u)) {
        if (--indegree[v] == 0) q.add(v);
    }
}
```

</details>

## Practice next

- [802. Find Eventual Safe States](https://leetcode.com/problems/find-eventual-safe-states/)
- [2115. Find All Possible Recipes from Given Supplies](https://leetcode.com/problems/find-all-possible-recipes-from-given-supplies/)
- [269. Alien Dictionary](https://leetcode.com/problems/alien-dictionary/) · may require Premium

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
