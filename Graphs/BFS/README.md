# Graph BFS

## Recognize
Unweighted shortest paths, levels, multi-source spread, coloring and parent-based cycle detection.

## Recall the invariant
Mark visited on enqueue; start every unvisited component when needed.

## Dry run
Rotting oranges: enqueue all rotten cells first; one minute per level. Cycle detection: visited neighbor other than parent indicates cycle in a simple undirected graph.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
Queue<Integer> q=new ArrayDeque<>();
boolean[] vis=new boolean[n];
for(int s=0;s<n;s++){if(vis[s])continue;vis[s]=true;q.add(s);while(!q.isEmpty()){int u=q.poll();for(int v:adj.get(u))if(!vis[v]){vis[v]=true;q.add(v);}}}
```

## Common mistakes / interview notes
O(V+E) time, O(V) extra excluding adjacency; grid O(rows*cols). Corrected disconnected cycle bug.

## Original committed solutions
- [994. Rotting Oranges](Multi-Source/994.%20Rotting%20Oranges)
- [785. Is Graph Bipartite?](Bipartite-Coloring/785.%20Is%20Graph%20Bipartite%3F)
- [886. Possible Bipartition](Bipartite-Coloring/886.%20Possible%20Bipartition)
- [Undirected Graph Cycle](Cycle-Detection/Undirected%20Graph%20Cycle)
- [1091. Shortest Path in Binary Matrix](Shortest-Path/1091.%20Shortest%20Path%20in%20Binary%20Matrix)

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [994. Rotting Oranges](Multi-Source/994.%20Rotting%20Oranges) | Original committed |
| [785. Is Graph Bipartite?](Bipartite-Coloring/785.%20Is%20Graph%20Bipartite%3F) | Original committed |
| [886. Possible Bipartition](Bipartite-Coloring/886.%20Possible%20Bipartition) | Original committed |
| [1091. Shortest Path in Binary Matrix](Shortest-Path/1091.%20Shortest%20Path%20in%20Binary%20Matrix) | Original committed |
| [127. Word Ladder](https://leetcode.com/problemset/?search=127) | Target — pending |
| [542. 01 Matrix](https://leetcode.com/problemset/?search=542) | Target — pending |
| [752. Open the Lock](https://leetcode.com/problemset/?search=752) | Target — pending |
| [909. Snakes and Ladders](https://leetcode.com/problemset/?search=909) | Target — pending |
| [GFG. BFS of Graph](GFG.%20BFS%20of%20Graph.java) | Recovered code |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
