# Stack and monotonic stack

## Recognize
Matching delimiters, next greater/smaller, greedy removal.

## Recall the invariant
Stack stores unresolved candidates; pop when current value resolves them.

## Dry run
Remove K Digits: 1432219, k=3 -> 1219; remove remaining digits from end.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
Deque<Integer> st=new ArrayDeque<>();
for(int i=0;i<a.length;i++){
 while(!st.isEmpty() && a[st.peek()]<a[i]) {int j=st.pop(); /* resolve j */}
 st.push(i);
}
```

## Common mistakes / interview notes
Each index pushed/popped at most once; O(n).

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [20. Valid Parentheses](20.%20Valid%20Parentheses.java) | Practiced — code pending |
| [402. Remove K Digits](402.%20Remove%20K%20Digits.java) | Practiced — code pending |
| [739. Daily Temperatures](https://leetcode.com/problemset/?search=739) | Target — pending |
| [496. Next Greater Element I](https://leetcode.com/problemset/?search=496) | Target — pending |
| [503. Next Greater Element II](https://leetcode.com/problemset/?search=503) | Target — pending |
| [84. Largest Rectangle in Histogram](https://leetcode.com/problemset/?search=84) | Target — pending |
| [155. Min Stack](https://leetcode.com/problemset/?search=155) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
