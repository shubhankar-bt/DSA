# A 35-minute Java mock interview

[Home](README.md) · [Tracker](TRACKER.md) · [How to revise](REVISION.md)

Choose one prompt. Keep the answer closed while you explain your approach.

- Find the largest sum of a non-empty contiguous part of an integer array.
- Transform `[1,2,3,4,5,6]` into `[5,6,1,2,3,4]` for k = 2. Ask what should happen for other values of k.
- Connect all cities with the smallest total construction cost. What happens if some cities are unreachable?

## Run the round

| Time | Say or do |
|---|---|
| 0–5 min | Restate the goal. Ask about size, valid inputs, duplicates, mutation, overflow and required output as relevant. Confirm one example. |
| 5–10 min | Explain the simple approach and its bottleneck. State what your variables represent and why each update is safe. |
| 10–30 min | Code in Java. Talk through the key decision and the stopping condition. |
| 30–35 min | Dry-run a normal case and a boundary case. Give time and extra space, including sorting, adjacency storage or recursion. |

If you get stuck, say what you know and ask a precise question. For example, “I can do this with a second array. Is constant extra space required?”

<details>
<summary>After coding · check the edge cases</summary>

- [Maximum Subarray](Arrays/Kadane/README.md) — `[-3,-2,-2]` gives -2. Confirm why zero is invalid.
- [Rotate Array](Arrays/Two-Pointers/README.md) — for right rotation of a non-empty array, reduce k modulo n. Reverse all, then the first k, then the rest. Test k = 0 and k > n.
- [MST](Graphs/Minimum-Spanning-Tree/README.md) — clarify undirected edges. If the accepted edge count is below V − 1, discuss the required failure result.

</details>

## After the round

Could you clarify constraints, explain why the approach works, write it independently, and test a failure case? Log the first step that needed help in [the tracker](TRACKER.md).
