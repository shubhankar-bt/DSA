# Linked list

## Recognize
Pointer rewiring, fast/slow, merge, reverse.

## Recall the invariant
Save next before changing links; use dummy when head may change.

## Dry run
1->2->3: reverse one link at a time; prev becomes new head.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
ListNode prev=null, cur=head;
while(cur!=null){ListNode next=cur.next;cur.next=prev;prev=cur;cur=next;}
return prev;
```

## Common mistakes / interview notes
Cycle entry: after meeting reset one pointer to head, move both one step.

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 141](https://leetcode.com/problemset/?search=141) | Previously practiced; original code not recovered |
| [LC 206](https://leetcode.com/problemset/?search=206) | Previously practiced; original code not recovered |
| [LC 21](https://leetcode.com/problemset/?search=21) | Previously practiced; original code not recovered |
| [LC 19](https://leetcode.com/problemset/?search=19) | Previously practiced; original code not recovered |
| [LC 142](https://leetcode.com/problemset/?search=142) | Previously practiced; original code not recovered |
| [LC 92](https://leetcode.com/problemset/?search=92) | Previously practiced; original code not recovered |
| [LC 143](https://leetcode.com/problemset/?search=143) | Target — pending |
| [LC 234](https://leetcode.com/problemset/?search=234) | Target — pending |
| [LC 2](https://leetcode.com/problemset/?search=2) | Target — pending |
| [LC 23](https://leetcode.com/problemset/?search=23) | Target — pending |
| [LC 146](https://leetcode.com/problemset/?search=146) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
