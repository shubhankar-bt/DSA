# Graph DFS

## Recognize
Connected components, flood fill, reachability.

## Recall the invariant
Mark on entry; recurse into unvisited neighbors; outer loop covers disconnected components.

## Dry run
Islands: increment count only when outer scan discovers unvisited land; DFS marks entire island.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
void dfs(int u,List<List<Integer>> adj,boolean[] vis){vis[u]=true;for(int v:adj.get(u))if(!vis[v])dfs(v,adj,vis);}
```

## Common mistakes / interview notes
Adjacency matrix traversal O(V²); list O(V+E).

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [200. Number of Islands](200.%20Number%20of%20Islands.java) | Recovered code |
| [547. Number of Provinces](547.%20Number%20of%20Provinces.java) | Recovered code |
| [733. Flood Fill](https://leetcode.com/problemset/?search=733) | Target — pending |
| [695. Max Area of Island](https://leetcode.com/problemset/?search=695) | Target — pending |
| [130. Surrounded Regions](https://leetcode.com/problemset/?search=130) | Target — pending |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problemset/?search=417) | Target — pending |
| [133. Clone Graph](https://leetcode.com/problemset/?search=133) | Target — pending |
| [GFG. DFS of Graph](GFG.%20DFS%20of%20Graph.java) | Recovered code |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
