# Disjoint set union

## Recognize
Dynamic connectivity, redundant edges, merging groups.

## Recall the invariant
Find roots; attach smaller component to larger; same root means already connected.

## Dry run
Accounts Merge: email->first index, union repeated emails, root->unique emails, sort then prepend name.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
int find(int x){return parent[x]==x?x:(parent[x]=find(parent[x]));}
boolean union(int u,int v){int a=find(u),b=find(v);if(a==b)return false;if(size[a]<size[b]){int t=a;a=b;b=t;}parent[b]=a;size[a]+=size[b];return true;}
```

## Common mistakes / interview notes
GFG representative-specific union must attach x root to y root. Standard size+compression amortized O(alpha(n)). Rank still pending.

## Original committed solutions
- [1319. Number of Operations to Make Network Connected](1319.%20Number%20of%20Operations%20to%20Make%20Network%20Connected)
- [684. Redundant Connection](684.%20Redundant%20Connection)
- [721. Accounts Merge](721.%20Accounts%20Merge)
- [GFG : Design Disjoint Set](GFG%20%3A%20Design%20Disjoint%20Set)

## Practice tracker
| Problem | Status |
|---|---|
| [LC 684](https://leetcode.com/problemset/?search=684) | Original committed |
| [LC 1319](https://leetcode.com/problemset/?search=1319) | Original committed |
| [LC 721](https://leetcode.com/problemset/?search=721) | Original committed |

| [LC 947](https://leetcode.com/problemset/?search=947) | Target — pending |
| [LC 990](https://leetcode.com/problemset/?search=990) | Target — pending |
| [LC 1202](https://leetcode.com/problemset/?search=1202) | Target — pending |
| [LC 827](https://leetcode.com/problemset/?search=827) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
