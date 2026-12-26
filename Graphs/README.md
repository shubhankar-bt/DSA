# Which graph algorithm fits?

[Home](../README.md) · [Tracker](../TRACKER.md) · [Interview checklist](../INTERVIEW.md)

First ask what a vertex represents, whether edges are directed, and whether all moves cost the same.

| What do I need? | Start here | What do I track? |
|---|---|---|
| Fewest equal-cost steps or simultaneous spread | [BFS](BFS/README.md) | Queue of nodes or cells, one level at a time |
| Two groups with no conflict | [BFS colouring](BFS/README.md) | Uncoloured, +1 or −1 in every component |
| Count islands or provinces | [DFS](DFS/README.md) | One new start per unseen component |
| Finish courses in order | [Kahn](Topological-Sort/README.md) | Remaining prerequisites |
| Cheapest path from one source, non-negative costs | [Dijkstra](Dijkstra/README.md) | Best total distance and optional parent |
| Merge groups or detect a redundant edge | [DSU](Disjoint-Set-Union/README.md) | Root of each group |
| Connect everyone at minimum total cost | [Kruskal or Prim](Minimum-Spanning-Tree/README.md) | Accepted edges or vertices already in the tree |
| Stop limits, bridges or all-pairs distances | [Advanced graphs](Advanced/README.md) | The extra constraint |

## Read the input before writing a loop

The same three cities with only one connection, 0–1, look like this in three formats.

```text
Edge list          Adjacency list       Adjacency matrix
[[0,1]]            0 → [1]              1 1 0
V = 3              1 → [0]              1 1 0
                   2 → []               0 0 1
```

City 2 still exists even though it never appears in the edge list. The diagonal in this province matrix means each city connects to itself. In a grid such as Islands, each cell is a position, and the allowed directions determine connections.

## Three questions worth practising

1. **Why O(V + E)?** With an adjacency list, a full traversal visits each vertex once and scans each edge once per direction. Scanning every matrix row instead takes O(V²).
2. **When do I mark visited?** Ordinary BFS marks on enqueue. DFS marks on entry. Dijkstra can discover cheaper paths later, so compare the polled distance with the current best.
3. **What does the heap key mean?** If reaching u already cost 7 and edge u–v costs 2, Dijkstra considers distance 9. Prim considers edge cost 2 when v is outside the tree.
