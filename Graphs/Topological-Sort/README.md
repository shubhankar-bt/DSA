# Kahn topological sort

## Recognize
Directed prerequisites and dependency ordering.

## Recall the invariant
Indegree counts remaining prerequisites; queue all zero-indegree nodes.

## Dry run
0->1,0->2,1->3,2->3: 3 becomes available only after both 1 and 2.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
// Build b -> a for prerequisite [a,b]
for(int i=0;i<n;i++)if(indegree[i]==0)q.add(i);
while(!q.isEmpty()){int u=q.poll();order[count++]=u;for(int v:adj.get(u))if(--indegree[v]==0)q.add(v);}
```

## Common mistakes / interview notes
Cycle if processed count < V. O(V+E).

## Original committed solutions
- [207. Course Schedule](Kahn/207.%20Course%20Schedule)
- [210. Course Schedule II](Kahn/210.%20Course%20Schedule%20II)

## Practice tracker
| Problem | Status |
|---|---|
| [LC 207](https://leetcode.com/problemset/?search=207) | Original committed |
| [LC 210](https://leetcode.com/problemset/?search=210) | Original committed |

| [LC 802](https://leetcode.com/problemset/?search=802) | Target — pending |
| [LC 2115](https://leetcode.com/problemset/?search=2115) | Target — pending |
| [LC 269](https://leetcode.com/problemset/?search=269) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
