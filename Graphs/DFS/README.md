# Graph DFS

[All graphs](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**What is one node in this input?**

## Try from memory

Choose a problem and answer aloud before opening the file.

| Problem | Recall question | File |
|---|---|---|
| DFS of Graph | How does marking on entry prevent a recursive loop? | [Code](GFG.%20DFS%20of%20Graph.java) |
| [200. Number of Islands](https://leetcode.com/problems/number-of-islands/) | Who increments the count, and who marks an entire island? | [Code](200.%20Number%20of%20Islands.java) |
| [547. Number of Provinces](https://leetcode.com/problems/number-of-provinces/) | Which row represents the current city? What does column j mean? | [Code](547.%20Number%20of%20Provinces.java) |

<details>
<summary>Check your answers by problem</summary>

- **DFS of Graph** — A recursive neighbour sees the current node already marked, so it cannot immediately recurse back.
- **LC 200** — The outer scan counts an unseen land cell once. DFS marks its entire four-directional component.
- **LC 547** — Row `current` gives all direct connections. A 1 at column j connects to city j. Recurse only when unseen.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

List → read the neighbours in `adj.get(u)`. Matrix → scan row u for columns v with `matrix[u][v] == 1`. Grid → a cell is a node and the allowed directions define its neighbours.

**Walk through it**

LC 547 with rows `110`, `110`, `001`. Starting from city 0 marks 0 and 1. The outer loop skips 1, then starts again at 2. Three cities, two provinces.

**Check yourself**

Count one new component in the outer loop. DFS marks everything reachable. A list costs O(V + E), a matrix O(V²), and a grid O(rows × cols). A deep recursive chain can exhaust the Java stack.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// LC 547, inside dfs(current, isConnected, vis)
vis[current] = true;
for (int j = 0; j < isConnected.length; j++) {
    if (isConnected[current][j] == 1 && !vis[j]) {
        dfs(j, isConnected, vis);
    }
}
```

</details>

## Practice next

- [733. Flood Fill](https://leetcode.com/problems/flood-fill/)
- [695. Max Area of Island](https://leetcode.com/problems/max-area-of-island/)
- [130. Surrounded Regions](https://leetcode.com/problems/surrounded-regions/)
- [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/)
- [133. Clone Graph](https://leetcode.com/problems/clone-graph/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
