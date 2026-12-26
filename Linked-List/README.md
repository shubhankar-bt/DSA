# Linked lists

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**Which link must change, and which node would I lose if I changed it now?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | When `fast` reaches null after n initial jumps, which node must go? | [Code](19.%20Remove%20Nth%20Node%20From%20End%20of%20List.java) |
| [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) | Your saved version collects and sorts. Can you reuse nodes and attach the leftover tail? | [Code](21.%20Merge%20Two%20Sorted%20Lists.java) |
| [92. Reverse Linked List II](https://leetcode.com/problems/reverse-linked-list-ii/) | Which nodes reconnect at the two ends of the reversed section? | [Add code](92.%20Reverse%20Linked%20List%20II.java) |
| [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Which two checks make the double jump safe? | [Code](141.%20Linked%20List%20Cycle.java) |
| [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) | After the first meeting, which pointer goes back to head? | [Add code](142.%20Linked%20List%20Cycle%20II.java) |
| [146. LRU Cache](https://leetcode.com/problems/lru-cache/) | Deferred. What must be found and moved in O(1) average time? | [Deferred](146.%20LRU%20Cache.java) |
| [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Why does `prev` become the new head? | [Add code](206.%20Reverse%20Linked%20List.java) |

<details>
<summary>Check your answers by problem</summary>

- **LC 19** — Remove the head by returning `head.next`. Otherwise stop fast at the tail and bypass `slow.next`.
- **LC 21** — Use a dummy and a tail. Attach the smaller node repeatedly, then link the remaining chain in one step.
- **LC 92** — Save the predecessor and the old first node of the reversed segment. The old first becomes its tail.
- **LC 141** — Check `fast != null && fast.next != null` before advancing fast twice.
- **LC 142** — Reset either pointer to head. Compare before advancing both one step at a time, including when the entry is head.
- **LC 146** — A map finds a node by key. A doubly linked list moves it to the recent end and removes the oldest node.
- **LC 206** — Each step puts the current node at the front of the reversed prefix. At termination that prefix is the whole list.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Draw three nodes before coding. For reversal, save the rest first. For deletion, stop immediately before the node to remove.

**Walk through it**

Reverse `1 → 2 → 3`. Save 2, set `1.next = null`, then move `prev` to 1 and `current` to 2. At the end `prev` points to 3 and the old head is the tail.

**Check yourself**

Moving a local pointer only changes your variable. Changing `slow.next` edits the list. Test one node and removal of the head. Iterative reversal takes O(n) time and O(1) space.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
ListNode prev = null, current = head;
while (current != null) {
    ListNode next = current.next;
    current.next = prev;
    prev = current;
    current = next;
}
return prev;
```

</details>

## Practice next

- [143. Reorder List](https://leetcode.com/problems/reorder-list/)
- [234. Palindrome Linked List](https://leetcode.com/problems/palindrome-linked-list/)
- [2. Add Two Numbers](https://leetcode.com/problems/add-two-numbers/)
- [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
