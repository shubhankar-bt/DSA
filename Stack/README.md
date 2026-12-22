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

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 20](https://leetcode.com/problemset/?search=20) | Previously practiced; original code not recovered |
| [LC 402](https://leetcode.com/problemset/?search=402) | Previously practiced; original code not recovered |
| [LC 739](https://leetcode.com/problemset/?search=739) | Target — pending |
| [LC 496](https://leetcode.com/problemset/?search=496) | Target — pending |
| [LC 503](https://leetcode.com/problemset/?search=503) | Target — pending |
| [LC 84](https://leetcode.com/problemset/?search=84) | Target — pending |
| [LC 155](https://leetcode.com/problemset/?search=155) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
