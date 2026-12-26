# How to practise and maintain this notebook

[Home](README.md) · [Tracker](TRACKER.md) · [Interview checklist](INTERVIEW.md)

## One study session

1. **Recall for 5 minutes.** Pick one due problem from the tracker. Read the title and cover the hint. Draw a tiny input in your notebook.
2. **Explain for 5 minutes.** Name your state, when it changes, and one edge case. For LC 994, what exactly is already in the queue at minute zero?
3. **Code for 20–30 minutes.** Start in a blank Java editor. If stuck, open the idea first, then the Java hint. Close the hint and finish from memory.
4. **Test for 5 minutes.** Trace a normal input and one that breaks a tempting shortcut. Say time and extra space aloud.
5. **Log one sentence.** In [TRACKER.md](TRACKER.md), write the mistake and next review date. When time is short, a five-minute dry run is useful.

## When to revisit

| Suggested day | What to do |
|---|---|
| 0 | Explain the solution after closing the code |
| 1 | Draw a small example from memory |
| 3 | Rewrite the tricky part in Java |
| 7 | Mix topics so the folder name cannot give away the pattern |
| 14 | Retry anything that still needs a hint |
| 30 | Solve a new variation under a time limit |

If you remember the code but cannot explain a line, change the input and trace that line. If you miss a day, resume with one due problem.

<details>
<summary>Optional 0–4 score for the tracker</summary>

0 = new, 1 = needed a hint, 2 = explained the logic, 3 = independently coded and tested, 4 = independently solved a new variation and explained tradeoffs. Use the simple words in the tracker if you prefer.

</details>

## Save a solution

**Existing problem** — open the pattern guide, follow **Add code**, then use GitHub’s pencil icon. Replace the TODO with your Java, save the change and change that row’s link label to **Code**. Keep its path unchanged. For a local clone, both edits can go in one commit.

**New problem** — pick the folder by the main idea. For example, Kruskal uses DSU but belongs in [Minimum Spanning Tree](Graphs/Minimum-Spanning-Tree/README.md). Pick one home and link to it from other patterns if useful.

1. Save the Java in that folder. Use `123. Problem Title.java` or `GFG. Problem Title.java` as the naming pattern.
2. Add a row to the pattern README. If no table exists yet, use the small example below. Replace the example with your problem and remove it from “Practice next” if listed there.
3. Open the link on GitHub to check it. Use `%20` for spaces in links and `%3F` for a literal question mark in a filename.

```markdown
| Problem | Recall question | File |
|---|---|---|
| [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Which link must I save first? | [Code](206.%20Reverse%20Linked%20List.java) |
```

The home page lists patterns, so adding a problem only changes its own pattern page. Keep progress in the tracker. For judge submissions, run one solution at a time with the required imports and platform node definitions.
