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

## Practice tracker
| Problem | Status |
|---|---|
| [LC 26](https://leetcode.com/problemset/?search=26) | Original committed |
| [LC 27](https://leetcode.com/problemset/?search=27) | Original committed |
| [LC 283](https://leetcode.com/problemset/?search=283) | Original committed |
| [LC 80](https://leetcode.com/problemset/?search=80) | Original committed |
| [LC 88](https://leetcode.com/problemset/?search=88) | Original committed |
| [LC 1](https://leetcode.com/problemset/?search=1) | Previously practiced; original code not recovered |
| [LC 15](https://leetcode.com/problemset/?search=15) | Previously practiced; original code not recovered |
| [LC 11](https://leetcode.com/problemset/?search=11) | Previously practiced; original code not recovered |
| [LC 75](https://leetcode.com/problemset/?search=75) | Target — pending |
| [LC 189](https://leetcode.com/problemset/?search=189) | Target — pending |
| [LC 167](https://leetcode.com/problemset/?search=167) | Target — pending |
| [LC 42](https://leetcode.com/problemset/?search=42) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
