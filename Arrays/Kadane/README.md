# Kadane

## Recognize
Maximum contiguous subarray sum.

## Recall the invariant
Best ending here = max(x, previous+x); global best includes all-negative arrays.

## Dry run
[-3,-2,-2] -> best -2, not 0.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
int cur=a[0], best=a[0];
for(int i=1;i<a.length;i++){cur=Math.max(a[i],cur+a[i]);best=Math.max(best,cur);}
```

## Common mistakes / interview notes
Interview revision priority: all-negative case.

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 53](https://leetcode.com/problemset/?search=53) | Previously practiced; original code not recovered |
| [LC 152](https://leetcode.com/problemset/?search=152) | Target — pending |
| [LC 918](https://leetcode.com/problemset/?search=918) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
