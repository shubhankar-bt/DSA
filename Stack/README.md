# Stacks and monotonic stacks

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**What previous item is still waiting for a match?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | What if a closing bracket appears when the stack is empty? | [Add code](20.%20Valid%20Parentheses.java) |
| [402. Remove K Digits](https://leetcode.com/problems/remove-k-digits/) | If digits are increasing and k remains, which end loses digits? | [Add code](402.%20Remove%20K%20Digits.java) |

<details>
<summary>Check your answers by problem</summary>

- **LC 20** — Reject immediately. Also reject mismatched pairs and leftover opening brackets.
- **LC 402** — Remove remaining digits from the right. An increasing prefix should be kept as small as possible.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Push unresolved items. A closing bracket needs the latest opening bracket. A smaller digit can replace earlier larger digits while removals remain.

**Walk through it**

LC 402 on `1432219` with k = 3. Pop 4 when 3 arrives, then 3 when 2 arrives, then the last 2 when 1 arrives. The result is `1219`.

**Check yourself**

For increasing digits, remove any leftover k digits from the end. Strip leading zeros and keep a single zero if empty. Each item enters and leaves at most once, O(n) time and space.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// Remove K Digits, using the end of the deque as the top
while (k > 0 && !digits.isEmpty() && digits.peekLast() > c) {
    digits.removeLast();
    k--;
}
digits.addLast(c);
```

</details>

## Practice next

- [739. Daily Temperatures](https://leetcode.com/problems/daily-temperatures/)
- [496. Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/)
- [503. Next Greater Element II](https://leetcode.com/problems/next-greater-element-ii/)
- [84. Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/)
- [155. Min Stack](https://leetcode.com/problems/min-stack/)

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
