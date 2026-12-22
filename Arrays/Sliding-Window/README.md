# Sliding window

## Recognize
Contiguous substring/subarray with fixed length or a condition that can be maintained while moving boundaries.

## Recall the invariant
Expand right; update state; shrink left until valid; record answer at the correct moment.

## Dry run
abcabcbb: window abc; next a forces removal of first a; max length 3.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
for (int r=0,l=0; r<a.length; r++) {
    // add a[r]
    while (invalid()) { /* remove a[l++] */ }
    // update answer
}
```

## Common mistakes / interview notes
Minimum window records while valid; negative sums can invalidate ordinary sum-window logic.

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 643](https://leetcode.com/problemset/?search=643) | Previously practiced; original code not recovered |
| [LC 3](https://leetcode.com/problemset/?search=3) | Previously practiced; original code not recovered |
| [LC 424](https://leetcode.com/problemset/?search=424) | Previously practiced; original code not recovered |
| [LC 567](https://leetcode.com/problemset/?search=567) | Previously practiced; original code not recovered |
| [LC 76](https://leetcode.com/problemset/?search=76) | Previously practiced; original code not recovered |
| [LC 209](https://leetcode.com/problemset/?search=209) | Target — pending |
| [LC 1004](https://leetcode.com/problemset/?search=1004) | Target — pending |
| [LC 438](https://leetcode.com/problemset/?search=438) | Target — pending |
| [LC 239](https://leetcode.com/problemset/?search=239) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
