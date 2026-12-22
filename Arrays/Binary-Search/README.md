# Binary search

## Recognize
Sorted search or monotonic feasibility predicate.

## Recall the invariant
Define interval and invariant before choosing mid updates.

## Dry run
Koko: speed too slow -> increase lo; feasible -> retain mid as candidate.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
while (lo < hi) {
    int mid = lo + (hi-lo)/2;
    if (feasible(mid)) hi = mid;
    else lo = mid+1;
}
```

## Common mistakes / interview notes
Use long for accumulated hours; distinguish exact search from first feasible.

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 33](https://leetcode.com/problemset/?search=33) | Previously practiced; original code not recovered |
| [LC 153](https://leetcode.com/problemset/?search=153) | Previously practiced; original code not recovered |
| [LC 34](https://leetcode.com/problemset/?search=34) | Previously practiced; original code not recovered |
| [LC 875](https://leetcode.com/problemset/?search=875) | Previously practiced; original code not recovered |
| [LC 704](https://leetcode.com/problemset/?search=704) | Previously practiced; original code not recovered |
| [LC 74](https://leetcode.com/problemset/?search=74) | Previously practiced; original code not recovered |
| [LC 162](https://leetcode.com/problemset/?search=162) | Target — pending |
| [LC 540](https://leetcode.com/problemset/?search=540) | Target — pending |
| [LC 1011](https://leetcode.com/problemset/?search=1011) | Target — pending |
| [LC 4](https://leetcode.com/problemset/?search=4) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
