# Advanced graphs

[All graphs](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**Which extra condition changes the algorithm?**

## First idea

A stop limit adds a dimension to shortest paths. All-pairs distances on small graphs suggest Floyd–Warshall. A single edge whose removal breaks connectivity is a bridge.

**Walk through it**

For at most one stop you can use two edges. A cheaper path with three edges is invalid. Use the previous round’s distances to update the next round, so each round adds at most one edge.

**Check yourself**

Start with bounded Bellman–Ford, then all-pairs paths, bridges and strongly connected components. For LC 332 each ticket must be used exactly once, an Eulerian path problem.

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// One round for a bounded number of flights
long[] next = dist.clone();
for (int[] f : flights) {
    int u = f[0], v = f[1];
    if (dist[u] != INF) next[v] = Math.min(next[v], dist[u] + f[2]);
}
dist = next;
```

</details>

## Practice next

- [787. Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/)
- [1334. Find the City With the Smallest Number of Neighbors at a Threshold Distance](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/)
- [1192. Critical Connections in a Network](https://leetcode.com/problems/critical-connections-in-a-network/)
- [332. Reconstruct Itinerary](https://leetcode.com/problems/reconstruct-itinerary/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
