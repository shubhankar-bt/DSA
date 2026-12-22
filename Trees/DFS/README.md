# Tree DFS

## Recognize
Subtree results, BST constraints, ancestors.

## Recall the invariant
Define what recursion returns; base case then combine child results.

## Dry run
Leaf depth 1; null depth 0. LCA returns matching node or combines two non-null branches.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
int depth(TreeNode r){if(r==null)return 0;return 1+Math.max(depth(r.left),depth(r.right));}
```

## Common mistakes / interview notes
BST bounds use long and strict inequalities; recursion space O(height).

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [104. Maximum Depth of Binary Tree](104.%20Maximum%20Depth%20of%20Binary%20Tree.java) | Practiced — code pending |
| [144. Binary Tree Preorder Traversal](144.%20Binary%20Tree%20Preorder%20Traversal.java) | Practiced — code pending |
| [94. Binary Tree Inorder Traversal](94.%20Binary%20Tree%20Inorder%20Traversal.java) | Practiced — code pending |
| [145. Binary Tree Postorder Traversal](145.%20Binary%20Tree%20Postorder%20Traversal.java) | Practiced — code pending |
| [98. Validate Binary Search Tree](98.%20Validate%20Binary%20Search%20Tree.java) | Practiced — code pending |
| [230. Kth Smallest Element in a BST](230.%20Kth%20Smallest%20Element%20in%20a%20BST.java) | Recovered code |
| [236. Lowest Common Ancestor of a Binary Tree](236.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree.java) | Recovered code |
| [543. Diameter of Binary Tree](543.%20Diameter%20of%20Binary%20Tree.java) | Practiced — code pending |
| [112. Path Sum](112.%20Path%20Sum.java) | Practiced — code pending |
| [226. Invert Binary Tree](226.%20Invert%20Binary%20Tree.java) | Practiced — code pending |
| [110. Balanced Binary Tree](https://leetcode.com/problemset/?search=110) | Target — pending |
| [124. Binary Tree Maximum Path Sum](https://leetcode.com/problemset/?search=124) | Target — pending |
| [105. Construct Binary Tree from Preorder and Inorder Traversal](https://leetcode.com/problemset/?search=105) | Target — pending |
| [437. Path Sum III](https://leetcode.com/problemset/?search=437) | Target — pending |
| [297. Serialize and Deserialize Binary Tree](https://leetcode.com/problemset/?search=297) | Target — pending |
| [Practice. Count Nodes in a Binary Tree](Practice.%20Count%20Nodes%20in%20a%20Binary%20Tree.java) | Discussed — code pending |
| [Practice. Sum of Nodes in a Binary Tree](Practice.%20Sum%20of%20Nodes%20in%20a%20Binary%20Tree.java) | Discussed — code pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
