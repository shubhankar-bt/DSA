# Tree BFS

[All trees](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**Does the answer depend on the level or the side visible from that level?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [102. Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Why freeze queue size before processing a level? | [Add code](102.%20Binary%20Tree%20Level%20Order%20Traversal.java) |
| [199. Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Which index gives the rightmost node in a left-first level? | [Add code](199.%20Binary%20Tree%20Right%20Side%20View.java) |

<details>
<summary>Check your answers by problem</summary>

- **LC 102** — Newly queued children belong to the next level. Freeze the current level size first.
- **LC 199** — With left-first enqueue order, index `size - 1` gives the last visible node at this level.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Put the root in a queue if present. Save the queue size once per level. Poll exactly that many nodes while adding their children.

**Walk through it**

Root 1 has children 2 and 3. Only 2 has a child, 5. The levels are `[1]`, `[2,3]`, `[5]`. The right view is `[1,3,5]` even though 5 belongs to the left subtree.

**Check yourself**

Process left before right to make the last node the rightmost one. O(n) time and O(maximum width) queue space, excluding output.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
while (!q.isEmpty()) {
    int size = q.size();
    for (int i = 0; i < size; i++) {
        TreeNode node = q.poll();
        if (i == size - 1) view.add(node.val);
        if (node.left != null) q.add(node.left);
        if (node.right != null) q.add(node.right);
    }
}
```

</details>

## Practice next

- [103. Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/)
- [637. Average of Levels in Binary Tree](https://leetcode.com/problems/average-of-levels-in-binary-tree/)
- [116. Populating Next Right Pointers in Each Node](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
