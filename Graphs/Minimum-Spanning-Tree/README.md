# Minimum spanning tree

## Recognize
Connect all vertices at minimum total edge cost.

## Recall the invariant
Kruskal sorts edges and accepts successful DSU unions; Prim grows tree using cheapest crossing edge.

## Dry run
Triangle weights 1,2,5: accept 1 and 2; reject 5 as cycle.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
// Kruskal reference outline
Arrays.sort(edges,Comparator.comparingInt(e->e[2]));
for(int[] e:edges)if(dsu.unionSet(e[0],e[1])){cost+=e[2];used++;}
```

## Common mistakes / interview notes
Kruskal: increment the selected-edge count only after a successful union; stop at V - 1. A disconnected graph has a spanning forest. Prim is next.

## Original committed solutions
- [GFG. Kruskal's MST — Union by Rank](GFG.%20Kruskals%20MST.java) — your implementation with path compression and early termination.

## Practice tracker
| Problem | Status |
|---|---|
| [GFG Kruskal's MST](GFG.%20Kruskals%20MST.java) | Code committed |
| [LC 1584](https://leetcode.com/problemset/?search=1584) | Target — pending |
| [LC 1135](https://leetcode.com/problemset/?search=1135) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
