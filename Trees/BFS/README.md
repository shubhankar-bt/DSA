# Tree BFS

## Recognize
Level order, level-specific answers, views.

## Recall the invariant
Snapshot queue size before processing each level.

## Dry run
Root 1 with children 2,3: levels [1], [2,3]; right view [1,3].

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
Queue<TreeNode> q=new ArrayDeque<>();
if(root!=null)q.add(root);
while(!q.isEmpty()){int n=q.size();for(int i=0;i<n;i++){TreeNode x=q.poll();if(x.left!=null)q.add(x.left);if(x.right!=null)q.add(x.right);}}
```

## Common mistakes / interview notes
Do not use changing queue size as loop bound.

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [102. Binary Tree Level Order Traversal](102.%20Binary%20Tree%20Level%20Order%20Traversal.java) | Practiced — code pending |
| [199. Binary Tree Right Side View](199.%20Binary%20Tree%20Right%20Side%20View.java) | Practiced — code pending |
| [103. Binary Tree Zigzag Level Order Traversal](https://leetcode.com/problemset/?search=103) | Target — pending |
| [637. Average of Levels in Binary Tree](https://leetcode.com/problemset/?search=637) | Target — pending |
| [116. Populating Next Right Pointers in Each Node](https://leetcode.com/problemset/?search=116) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
