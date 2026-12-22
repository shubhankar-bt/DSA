# Heap / priority queue

## Recognize
Top k, streaming extremes, scheduling.

## Recall the invariant
Maintain heap of relevant candidates; choose comparator carefully.

## Dry run
Top 2 of [4,1,7]: heap retains 4,7.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
PriorityQueue<Integer> pq=new PriorityQueue<>();
for(int x:a){pq.add(x);if(pq.size()>k)pq.poll();}
```

## Common mistakes / interview notes
Top-k frequency LC347 was practiced under hashing; revisit heap variant.

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|


| [LC 215](https://leetcode.com/problemset/?search=215) | Target — pending |
| [LC 973](https://leetcode.com/problemset/?search=973) | Target — pending |
| [LC 295](https://leetcode.com/problemset/?search=295) | Target — pending |
| [LC 621](https://leetcode.com/problemset/?search=621) | Target — pending |
| [LC 23](https://leetcode.com/problemset/?search=23) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
