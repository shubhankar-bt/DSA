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

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 200](https://leetcode.com/problemset/?search=200) | Previously practiced; original code not recovered |
| [LC 547](https://leetcode.com/problemset/?search=547) | Previously practiced; original code not recovered |
| [LC 733](https://leetcode.com/problemset/?search=733) | Target — pending |
| [LC 695](https://leetcode.com/problemset/?search=695) | Target — pending |
| [LC 130](https://leetcode.com/problemset/?search=130) | Target — pending |
| [LC 417](https://leetcode.com/problemset/?search=417) | Target — pending |
| [LC 133](https://leetcode.com/problemset/?search=133) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
