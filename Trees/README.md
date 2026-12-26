# Trees

[Home](../README.md) · [Tracker](../TRACKER.md)

Choose [DFS](DFS/README.md) when a parent needs answers from its children. Choose [BFS](BFS/README.md) when the answer depends on a level.

```text
        1
      /   \
     2     3
    / \     \
   4   5     6
```

Try all four traversals from memory. Then give the depth in nodes, diameter in edges and lowest common ancestor of 4 and 5.

<details>
<summary>Check the answers</summary>

| Task | Result | Recall |
|---|---|---|
| Preorder | 1 2 4 5 3 6 | Root first |
| Inorder | 4 2 5 1 3 6 | Root between children |
| Postorder | 4 5 2 6 3 1 | Root last |
| Level order | [1], [2,3], [4,5,6] | Freeze queue size |
| Depth | 3 nodes | One plus larger child height |
| Diameter | 4 edges | Path 4 → 2 → 1 → 3 → 6 |
| LCA of 4 and 5 | 2 | Both sides returned a match |

</details>

Before writing a helper, finish the sentence “For the subtree rooted here, this method returns ___.” For BST validation also specify the lower and upper bounds inherited from ancestors.
