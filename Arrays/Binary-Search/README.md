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

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [33. Search in Rotated Sorted Array](33.%20Search%20in%20Rotated%20Sorted%20Array.java) | Practiced — code pending |
| [153. Find Minimum in Rotated Sorted Array](153.%20Find%20Minimum%20in%20Rotated%20Sorted%20Array.java) | Recovered code |
| [34. Find First and Last Position of Element in Sorted Array](34.%20Find%20First%20and%20Last%20Position%20of%20Element%20in%20Sorted%20Array.java) | Recovered code |
| [875. Koko Eating Bananas](875.%20Koko%20Eating%20Bananas.java) | Practiced — code pending |
| [704. Binary Search](704.%20Binary%20Search.java) | Practiced — code pending |
| [74. Search a 2D Matrix](74.%20Search%20a%202D%20Matrix.java) | Practiced — code pending |
| [162. Find Peak Element](https://leetcode.com/problemset/?search=162) | Target — pending |
| [540. Single Element in a Sorted Array](https://leetcode.com/problemset/?search=540) | Target — pending |
| [1011. Capacity To Ship Packages Within D Days](https://leetcode.com/problemset/?search=1011) | Target — pending |
| [4. Median of Two Sorted Arrays](https://leetcode.com/problemset/?search=4) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
