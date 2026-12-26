# Tree DFS and BSTs

[All trees](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**What should this call return to its parent?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [94. Binary Tree Inorder Traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/) | Can you visit left, root, right without a list of children? | [Add code](94.%20Binary%20Tree%20Inorder%20Traversal.java) |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Can a descendant break an ancestor’s bound? Try values 5, 10, then 4 in the right subtree. Use strict long bounds. | [Add code](98.%20Validate%20Binary%20Search%20Tree.java) |
| [104. Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | What does a null child return, and how do you choose one height? | [Add code](104.%20Maximum%20Depth%20of%20Binary%20Tree.java) |
| [112. Path Sum](https://leetcode.com/problems/path-sum/) | Why must the remaining target reach zero at a leaf? | [Add code](112.%20Path%20Sum.java) |
| [144. Binary Tree Preorder Traversal](https://leetcode.com/problems/binary-tree-preorder-traversal/) | Where does the root visit go before recursion? | [Add code](144.%20Binary%20Tree%20Preorder%20Traversal.java) |
| [145. Binary Tree Postorder Traversal](https://leetcode.com/problems/binary-tree-postorder-traversal/) | Which two calls finish before the root is recorded? | [Add code](145.%20Binary%20Tree%20Postorder%20Traversal.java) |
| [226. Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | What do the two children become after swapping? | [Add code](226.%20Invert%20Binary%20Tree.java) |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Why does inorder produce a sorted list and why is the index k − 1? | [Code](230.%20Kth%20Smallest%20Element%20in%20a%20BST.java) |
| [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | If only the left call returns a node, what is passed upward? | [Code](236.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree.java) |
| [543. Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | How do you count the path through a node while returning only one height? | [Add code](543.%20Diameter%20of%20Binary%20Tree.java) |
| Count Nodes in a Binary Tree | What contribution does the current node make? | [Add code](Practice.%20Count%20Nodes%20in%20a%20Binary%20Tree.java) |
| Sum of Nodes in a Binary Tree | Which value replaces the 1 in the counting recurrence? | [Add code](Practice.%20Sum%20of%20Nodes%20in%20a%20Binary%20Tree.java) |

<details>
<summary>Check your answers by problem</summary>

- **LC 94** — Recurse left, record the value, recurse right.
- **LC 98** — The 4 violates the lower bound of 5 even though it is less than its parent 10. Pass strict bounds to both children.
- **LC 104** — Null returns 0. Return one plus the larger child height.
- **LC 112** — The requested path must end at a leaf. Subtract the current value and only accept zero remaining there.
- **LC 144** — Record the root first, then visit left and right.
- **LC 145** — Finish the left and right subtrees before recording the root.
- **LC 226** — Swap left and right at every node, recursively processing both subtrees.
- **LC 230** — The BST property puts smaller keys first. A one-based k maps to zero-based index `k - 1`.
- **LC 236** — Return the single non-null result. If both are non-null, this root is the split.
- **LC 543** — Update the best edge count with left height + right height. Return 1 + max of the two heights in nodes.
- **Count Nodes in a Binary Tree** — Return 0 for null, otherwise 1 + left count + right count.
- **Sum of Nodes in a Binary Tree** — Return 0 for null, otherwise the node value + left sum + right sum.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Choose a return type and a null value. Then combine the answers from the left and right children. For traversal, decide when to visit the root.

**Walk through it**

With root 1, children 2 and 3, and nodes 4 and 5 below 2, LCA(4,5) returns 2 at the split. At node 1 the left result is 2 and the right is null, so 1 passes 2 upward.

**Check yourself**

Depth takes the larger height. Counting nodes adds both counts. Diameter combines both heights for a candidate but returns one height. Full DFS takes O(n) time and O(h) stack for height h. LC 230 also saves n values.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// LC 236, assuming both targets exist
if (root == null || root == p || root == q) return root;
TreeNode left = lowestCommonAncestor(root.left, p, q);
TreeNode right = lowestCommonAncestor(root.right, p, q);
if (left != null && right != null) return root;
return left != null ? left : right;
```

</details>

## Practice next

- [110. Balanced Binary Tree](https://leetcode.com/problems/balanced-binary-tree/)
- [124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/)
- [105. Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/)
- [437. Path Sum III](https://leetcode.com/problems/path-sum-iii/)
- [297. Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
