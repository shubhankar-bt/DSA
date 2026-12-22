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

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 102](https://leetcode.com/problemset/?search=102) | Previously practiced; original code not recovered |
| [LC 199](https://leetcode.com/problemset/?search=199) | Previously practiced; original code not recovered |
| [LC 103](https://leetcode.com/problemset/?search=103) | Target — pending |
| [LC 637](https://leetcode.com/problemset/?search=637) | Target — pending |
| [LC 116](https://leetcode.com/problemset/?search=116) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
