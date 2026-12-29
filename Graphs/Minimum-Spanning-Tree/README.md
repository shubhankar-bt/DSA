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
| Prim’s MST | Why can node 3 appear twice in the heap? When do you pay for it? | [Code](GFG.%20Prims%20MST.java) |

<details>
<summary>Check your answers by problem</summary>

- **Kruskal’s MST** — Only an edge connecting distinct components belongs in the tree. Charge it once and increase the accepted count once.

</details>

<details>
<summary>Kruskal · dry run and common mistake</summary>

Kruskal sorts all edges by weight. Use [DSU](../Disjoint-Set-Union/README.md) to accept an edge only when it joins two groups. For a connected graph stop at V − 1 accepted edges.

**Walk through it**

Use the four-node example from practice. Accept 0–1 (1) and 1–3 (2). Skip 0–3 (3) because a path already exists. Accept 0–2 (4). Three edges, total 7. There is no need to examine 2–3 (5).

**Check yourself**

Increment `count` only after a successful union. If fewer than V − 1 edges are accepted, the saved code returns a forest weight. Ask how to report disconnected inputs. For connected graphs sorting dominates at O(E log E). Allow O(V + E) extra space including Java’s comparator sort.

</details>

<details>
<summary>Kruskal Java hint · open after your attempt</summary>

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

<details>
<summary>Prim · dry run and the two visited checks</summary>

Grow one tree. Choose the cheapest edge from any vertex in the tree to a vertex outside it. The adjacency list stores `[neighbour, weight]`. The heap stores `(weight, node)`.

| Poll | Decision | Total |
|---|---|---|
| (0, 0) | Start at 0 for free | 0 |
| (1, 1) | Take 0–1 | 1 |
| (2, 3) | Take 1–3 | 3 |
| (3, 3) | Skip, 3 already joined | 3 |
| (4, 2) | Take 0–2 | 7 |
| (5, 2) | Skip, 2 already joined | 7 |

**On insertion**, checking the neighbour avoids unnecessary entries. Both routes to 3 were offered while it was unvisited.

**On polling**, skip visited nodes before adding the weight. This prevents double counting. Leave even vertex 0 unmarked until its first poll.

The supplied code assumes a non-empty connected graph. On disconnected input it covers only the component containing 0.

</details>

<details>
<summary>Prim · why does the heap add a logarithmic factor?</summary>

For a heap of size H, peek costs O(1). Poll and offer take O(log H) heap work, with array growth amortized for offer.

- Each accepted vertex has its adjacency list scanned once. Total scan time is O(V + E).
- Different edges can target the same vertex. Up to O(E) candidates can be offered and polled, each costing at most O(log(E + 1)) amortized.
- **Time** is O(V + E log(E + 1)), usually written O(E log V) for connected simple graphs.
- **Extra space** is O(V + E) for the visited array and heap, excluding the input graph.

If reaching u cost 7 and edge u–v costs 2, [Dijkstra](../Dijkstra/README.md) considers distance 9. Prim offers edge cost 2.

</details>

## Practice next

- [1584. Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/)
- [1135. Connecting Cities With Minimum Cost](https://leetcode.com/problems/connecting-cities-with-minimum-cost/) · may require Premium

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
