# Disjoint set union (DSU)

[All graphs](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**Do these two items already belong to the same group?**

## Try from memory

Choose a problem and answer aloud before opening the file.

| Problem | Recall question | File |
|---|---|---|
| Design Disjoint Set | The problem fixes the representative. Which root must become the parent? | [Code](GFG%20%3A%20Design%20Disjoint%20Set) |
| [684. Redundant Connection](https://leetcode.com/problems/redundant-connection/) | Both variants are saved. Run one at a time. What does a failed union prove? | [Code](684.%20Redundant%20Connection) |
| [721. Accounts Merge](https://leetcode.com/problems/accounts-merge/) | Why group emails by the final root instead of their first owner? | [Code](721.%20Accounts%20Merge) |
| [1319. Number of Operations to Make Network Connected](https://leetcode.com/problems/number-of-operations-to-make-network-connected/) | When does the component count decrease? How many cables do c groups require? | [Code](1319.%20Number%20of%20Operations%20to%20Make%20Network%20Connected) |

<details>
<summary>Check your answers by problem</summary>

- **Design Disjoint Set** — For this specific GFG version attach the first root to the second root to preserve the required representative.
- **LC 684** — The endpoints are already connected, so the new edge closes a cycle.
- **LC 721** — Later unions can change a representative. Find the final root of each email’s owner, group, sort and prepend the name.
- **LC 1319** — Only a successful merge reduces components. Connecting c components requires c − 1 spare cables.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Use `find` on both endpoints. Equal roots mean the union changes nothing. Otherwise join the roots. With size, add sizes. With rank, increment the winning rank only on a tie.

**Walk through it**

LC 721 with account 0 holding `[a,b]`, account 1 holding `[b,c]` and account 2 holding `[c,d]`. Shared b joins 0 and 1. Shared c joins 1 and 2. Call `find` on each email’s saved owner after all unions to collect `[a,b,c,d]`.

**Check yourself**

Path compression shortens paths. Rank remains an upper bound on height. With rank or size plus compression, operations cost amortized O(α(n)) after O(n) initialization, using O(n) space. LC 721 also needs email grouping and sorting.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// Union by rank, after finding roots pu and pv
if (pu == pv) return false;
if (rank[pu] < rank[pv]) {
    parent[pu] = pv;
} else {
    parent[pv] = pu;
    if (rank[pu] == rank[pv]) rank[pu]++;
}
return true;
```

</details>

See how [Kruskal](../Minimum-Spanning-Tree/README.md) turns a successful union into a selected edge.

## Practice next

- [947. Most Stones Removed with Same Row or Column](https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/)
- [990. Satisfiability of Equality Equations](https://leetcode.com/problems/satisfiability-of-equality-equations/)
- [1202. Smallest String With Swaps](https://leetcode.com/problems/smallest-string-with-swaps/)
- [827. Making A Large Island](https://leetcode.com/problems/making-a-large-island/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
