# Minimum spanning tree (MST)

[All graphs](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**How cheaply can I connect every vertex of an undirected graph?**

Try this graph first. The numbers in brackets are vertices. The other numbers are edge costs.

```text
[0] ----1---- [1]
 |  \          |
 4    3        2
 |      \      |
[2] ----5---- [3]
```

## Try from memory

Choose a problem and answer aloud before opening the file.

| Problem | Recall question | File |
|---|---|---|
| Kruskal’s MST | Why must the weight and count change together only after a successful union? | [Code](GFG.%20Kruskals%20MST.java) |

<details>
<summary>Check your answers by problem</summary>

- **Kruskal’s MST** — Only an edge connecting distinct components belongs in the tree. Charge it once and increase the accepted count once.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Kruskal sorts all edges by weight. Use [DSU](../Disjoint-Set-Union/README.md) to accept an edge only when it joins two groups. For a connected graph stop at V − 1 accepted edges.

**Walk through it**

Use the four-node example from practice. Accept 0–1 (1) and 1–3 (2). Skip 0–3 (3) because a path already exists. Accept 0–2 (4). Three edges, total 7. There is no need to examine 2–3 (5).

**Check yourself**

Increment `count` only after a successful union. If fewer than V − 1 edges are accepted, the saved code returns a forest weight. Ask how to report disconnected inputs. For connected graphs sorting dominates at O(E log E). Allow O(V + E) extra space including Java’s comparator sort.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));
int total = 0, count = 0;
for (int[] edge : edges) {
    if (!dsu.unionSet(edge[0], edge[1])) continue;
    total += edge[2];
    if (++count == V - 1) break;
}
return total;
```

</details>

## Next up · Prim’s algorithm

Start at 0 on the same graph. Keep candidate edges in a min-heap. Each time you add a new vertex, pay only for its incoming edge and offer its edges to unvisited neighbours. Skip already visited destinations when polling. Can you match Kruskal’s total? Compare this heap key with [Dijkstra’s total distance](../Dijkstra/README.md).

## Practice next

- [1584. Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/)
- [1135. Connecting Cities With Minimum Cost](https://leetcode.com/problems/connecting-cities-with-minimum-cost/) · may require Premium

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
