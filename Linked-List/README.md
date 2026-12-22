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

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [141. Linked List Cycle](141.%20Linked%20List%20Cycle.java) | Recovered code |
| [206. Reverse Linked List](206.%20Reverse%20Linked%20List.java) | Practiced — code pending |
| [21. Merge Two Sorted Lists](21.%20Merge%20Two%20Sorted%20Lists.java) | Recovered code |
| [19. Remove Nth Node From End of List](19.%20Remove%20Nth%20Node%20From%20End%20of%20List.java) | Recovered code |
| [142. Linked List Cycle II](142.%20Linked%20List%20Cycle%20II.java) | Practiced — code pending |
| [92. Reverse Linked List II](92.%20Reverse%20Linked%20List%20II.java) | Practiced — code pending |
| [143. Reorder List](https://leetcode.com/problemset/?search=143) | Target — pending |
| [234. Palindrome Linked List](https://leetcode.com/problemset/?search=234) | Target — pending |
| [2. Add Two Numbers](https://leetcode.com/problemset/?search=2) | Target — pending |
| [23. Merge k Sorted Lists](https://leetcode.com/problemset/?search=23) | Target — pending |
| [146. LRU Cache](146.%20LRU%20Cache.java) | Deferred — code pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
