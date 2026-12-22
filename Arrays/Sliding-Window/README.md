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

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [643. Maximum Average Subarray I](643.%20Maximum%20Average%20Subarray%20I.java) | Practiced — code pending |
| [3. Longest Substring Without Repeating Characters](3.%20Longest%20Substring%20Without%20Repeating%20Characters.java) | Practiced — code pending |
| [424. Longest Repeating Character Replacement](424.%20Longest%20Repeating%20Character%20Replacement.java) | Practiced — code pending |
| [567. Permutation in String](567.%20Permutation%20in%20String.java) | Recovered code |
| [76. Minimum Window Substring](76.%20Minimum%20Window%20Substring.java) | Discussed — code pending |
| [209. Minimum Size Subarray Sum](https://leetcode.com/problemset/?search=209) | Target — pending |
| [1004. Max Consecutive Ones III](https://leetcode.com/problemset/?search=1004) | Target — pending |
| [438. Find All Anagrams in a String](https://leetcode.com/problemset/?search=438) | Target — pending |
| [239. Sliding Window Maximum](https://leetcode.com/problemset/?search=239) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
