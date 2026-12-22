# Dijkstra

## Recognize
Minimum accumulated cost with nonnegative edge weights.

## Recall the invariant
Min heap by total distance; relax edges; skip stale entries.

## Dry run
0->1 cost 2, 0->2 cost 1, 2->3 cost 2, 0->3 cost 10: shortest to 3 is 3. Old heap entry 10 is stale.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
long[] dist=new long[n];Arrays.fill(dist,Long.MAX_VALUE);dist[src]=0;
PriorityQueue<long[]> pq=new PriorityQueue<>(Comparator.comparingLong(a->a[1]));pq.add(new long[]{src,0});
while(!pq.isEmpty()){long[] p=pq.poll();int u=(int)p[0];if(p[1]!=dist[u])continue;for(int[] e:adj.get(u)){int v=e[0];long nd=p[1]+e[1];if(nd<dist[v]){dist[v]=nd;pq.add(new long[]{v,nd});}}}
```

## Common mistakes / interview notes
Two GFG solutions committed. No BFS level loop. Heap O(E log E) time for lazy entries, O(V+E) space including heap/adjacency. Parent array reconstructs path.

## Original committed solutions
- [GFG : Dijkstra Algorithm](GFG%20%3A%20Dijkstra%20Algorithm)
- [GFG : Shortest Path from Source to Destination](GFG%20%3A%20Shortest%20Path%20from%20Source%20to%20Destination)

## Practice tracker
| Problem | Status |
|---|---|


| [LC 743](https://leetcode.com/problemset/?search=743) | Target — pending |
| [LC 1631](https://leetcode.com/problemset/?search=1631) | Target — pending |
| [LC 1514](https://leetcode.com/problemset/?search=1514) | Target — pending |
| [LC 1976](https://leetcode.com/problemset/?search=1976) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
