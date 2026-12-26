# Graph BFS

[All graphs](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**What goes into the queue at the beginning, and what does one level mean?**

## Try from memory

Choose a problem and answer aloud before opening the file.

| Problem | Recall question | File |
|---|---|---|
| BFS of Graph | When does a neighbour become visited in the traversal from 0? | [Code](GFG.%20BFS%20of%20Graph.java) |
| [785. Is Graph Bipartite?](https://leetcode.com/problems/is-graph-bipartite/) | How would you find an odd cycle in a disconnected component? | [Code](Bipartite-Coloring/785.%20Is%20Graph%20Bipartite%3F) |
| [886. Possible Bipartition](https://leetcode.com/problems/possible-bipartition/) | Why allocate n + 1 lists and add both directions? | [Code](Bipartite-Coloring/886.%20Possible%20Bipartition) |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | When two rotten oranges reach the same cell, how many times should fresh decrease? | [Code](Multi-Source/994.%20Rotting%20Oranges) |
| [1091. Shortest Path in Binary Matrix](https://leetcode.com/problems/shortest-path-in-binary-matrix/) | Why is the answer 1 for `[[0]]`? Which eight moves are allowed? | [Code](Shortest-Path/1091.%20Shortest%20Path%20in%20Binary%20Matrix) |
| Undirected Graph Cycle | Which visited neighbour is safe to ignore in a simple undirected graph? | [Code](Cycle-Detection/Undirected%20Graph%20Cycle) |

<details>
<summary>Check your answers by problem</summary>

- **BFS of Graph** — Mark when adding to the queue, including the starting vertex.
- **LC 785** — Start BFS from every uncoloured component. Assign the opposite colour and reject an edge joining equal colours.
- **LC 886** — People use labels 1 through n. Dislike constraints work both ways.
- **LC 994** — Decrease once when the cell first becomes rotten. Mark it before enqueueing it.
- **LC 1091** — The starting cell counts as one. Use horizontal, vertical and diagonal neighbours. Check blocked endpoints first.
- **Undirected Graph Cycle** — Ignore the parent edge. Any other already visited neighbour signals a cycle in this simple undirected graph.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Mark each node when you enqueue it for ordinary BFS. Start from every source at once for simultaneous spread. For a whole disconnected graph, start another traversal at each unseen vertex.

**Walk through it**

LC 994 on `[2,1,1,1,2]`. Both ends start in the queue. Minute 1 rots the two outer fresh cells. Minute 2 rots the centre once. Marking it immediately prevents double counting.

**Check yourself**

LC 994 starts at minute 0. LC 1091 counts cells, so an open 1×1 grid has distance 1. Adjacency list traversal costs O(V + E) time and O(V) extra space. A grid with a fixed number of directions costs O(rows × cols) time and at most that much space.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// LC 994, after queuing all rotten cells and counting fresh ones
while (!q.isEmpty() && fresh > 0) {
    int size = q.size();
    for (int i = 0; i < size; i++) {
        int[] cell = q.poll();
        for (int[] dir : directions) {
            int r = cell[0] + dir[0], c = cell[1] + dir[1];
            if (r < 0 || r >= rows || c < 0 || c >= cols) continue;
            if (grid[r][c] != 1) continue;
            grid[r][c] = 2;
            fresh--;
            q.add(new int[]{r, c});
        }
    }
    minutes++;
}
return fresh == 0 ? minutes : -1;
```

</details>

## Practice next

- [127. Word Ladder](https://leetcode.com/problems/word-ladder/)
- [542. 01 Matrix](https://leetcode.com/problems/01-matrix/)
- [752. Open the Lock](https://leetcode.com/problems/open-the-lock/)
- [909. Snakes and Ladders](https://leetcode.com/problems/snakes-and-ladders/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
