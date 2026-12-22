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

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 104](https://leetcode.com/problemset/?search=104) | Previously practiced; original code not recovered |
| [LC 144](https://leetcode.com/problemset/?search=144) | Previously practiced; original code not recovered |
| [LC 94](https://leetcode.com/problemset/?search=94) | Previously practiced; original code not recovered |
| [LC 145](https://leetcode.com/problemset/?search=145) | Previously practiced; original code not recovered |
| [LC 98](https://leetcode.com/problemset/?search=98) | Previously practiced; original code not recovered |
| [LC 230](https://leetcode.com/problemset/?search=230) | Previously practiced; original code not recovered |
| [LC 236](https://leetcode.com/problemset/?search=236) | Previously practiced; original code not recovered |
| [LC 543](https://leetcode.com/problemset/?search=543) | Previously practiced; original code not recovered |
| [LC 112](https://leetcode.com/problemset/?search=112) | Previously practiced; original code not recovered |
| [LC 226](https://leetcode.com/problemset/?search=226) | Previously practiced; original code not recovered |
| [LC 110](https://leetcode.com/problemset/?search=110) | Target — pending |
| [LC 124](https://leetcode.com/problemset/?search=124) | Target — pending |
| [LC 105](https://leetcode.com/problemset/?search=105) | Target — pending |
| [LC 437](https://leetcode.com/problemset/?search=437) | Target — pending |
| [LC 297](https://leetcode.com/problemset/?search=297) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
