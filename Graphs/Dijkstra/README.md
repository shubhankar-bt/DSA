# Dijkstra’s algorithm

[All graphs](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**What is the cheapest total distance from one source, with non-negative weights?**

## Try from memory

Choose a problem and answer aloud before opening the file.

| Problem | Recall question | File |
|---|---|---|
| Dijkstra Algorithm | Why can the same node appear twice in your priority queue? | [Code](GFG%20%3A%20Dijkstra%20Algorithm) |
| Shortest Path from Source to Destination | When do you overwrite a parent and when do you return `[-1]`? | [Code](GFG%20%3A%20Shortest%20Path%20from%20Source%20to%20Destination) |

<details>
<summary>Check your answers by problem</summary>

- **Dijkstra Algorithm** — A later relaxation can improve an earlier estimate. Discard the older entry when it is polled.
- **Shortest Path from Source to Destination** — Update the parent on strict improvement. Return `[-1]` if the destination distance is still infinite.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Start with distance 0 for the source and infinity elsewhere. Poll the smallest total distance. Skip an entry if a better distance is already known. Push a neighbour only on strict improvement.

**Walk through it**

Edges `0–1 (10)`, `0–2 (1)`, `2–1 (3)`. From 0, queue `(1,2)` and `(10,1)` as `(distance,node)`. Through 2, improve node 1 to 4 and set `parent[1] = 2`. Later ignore `(10,1)`. Trace `1 → 2 → 0` backwards, then reverse.

**Check yourself**

A node can improve after entering the queue. Your two files use different containers for distances. The lazy heap may hold O(E) entries. For simple graphs the usual bound is O((V + E) log V) time and O(V + E) space. Use long if path sums could overflow int.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// Inside the loop, with an int[] dist and int-safe input bounds
Pair item = pq.poll();
int u = item.node();
if (item.dist() > dist[u]) continue;
// For each neighbour v with edge weight w
int candidate = dist[u] + w;
if (candidate < dist[v]) {
    dist[v] = candidate;
    parent[v] = u;
    pq.add(new Pair(candidate, v));
}
```

</details>

## Practice next

- [743. Network Delay Time](https://leetcode.com/problems/network-delay-time/)
- [1631. Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/)
- [1514. Path with Maximum Probability](https://leetcode.com/problems/path-with-maximum-probability/)
- [1976. Number of Ways to Arrive at Destination](https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
