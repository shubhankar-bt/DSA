# Two pointers

## Recognize
Sorted pairs, triplets, opposite ends or stable in-place compaction.

## Recall the invariant
Maintain a valid prefix or shrink a search interval; move only the pointer justified by the invariant.

## Dry run
[0,1,1,2] -> unique prefix [0,1,2]; read pointer always advances, write pointer advances only on acceptance.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
int i = 0;
for (int j = 0; j < a.length; j++) {
    if (keep(a[j])) a[i++] = a[j];
} // i is accepted count
```

## Common mistakes / interview notes
For LC80 first two elements are allowed, not necessarily equal. LC88 write backwards.

## Original committed solutions
- [26. Remove Duplicates from Sorted Array](In-Place-Modification/26.%20Remove%20Duplicates%20from%20Sorted%20Array)
- [27. Remove Element](In-Place-Modification/27.%20Remove%20Element)
- [283. Move Zeroes](In-Place-Modification/283.%20Move%20Zeroes)
- [80. Remove Duplicates from Sorted Array II](In-Place-Modification/80.%20Remove%20Duplicates%20from%20Sorted%20Array%20II)
- [88. Merge Sorted Array](In-Place-Modification/88.%20Merge%20Sorted%20Array)

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [26. Remove Duplicates from Sorted Array](In-Place-Modification/26.%20Remove%20Duplicates%20from%20Sorted%20Array) | Original committed |
| [27. Remove Element](In-Place-Modification/27.%20Remove%20Element) | Original committed |
| [283. Move Zeroes](In-Place-Modification/283.%20Move%20Zeroes) | Original committed |
| [80. Remove Duplicates from Sorted Array II](In-Place-Modification/80.%20Remove%20Duplicates%20from%20Sorted%20Array%20II) | Original committed |
| [88. Merge Sorted Array](In-Place-Modification/88.%20Merge%20Sorted%20Array) | Original committed |
| [1. Two Sum](1.%20Two%20Sum.java) | Practiced — code pending |
| [15. 3Sum](15.%203Sum.java) | Practiced — code pending |
| [11. Container With Most Water](11.%20Container%20With%20Most%20Water.java) | Practiced — code pending |
| [75. Sort Colors](https://leetcode.com/problemset/?search=75) | Target — pending |
| [189. Rotate Array](In-Place-Modification/189.%20Rotate%20Array.java) | Discussed — code pending |
| [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problemset/?search=167) | Target — pending |
| [42. Trapping Rain Water](https://leetcode.com/problemset/?search=42) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
