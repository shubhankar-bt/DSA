# Sliding window

[All arrays](../README.md) · [Home](../../README.md) · [Tracker](../../TRACKER.md) · [How to revise](../../REVISION.md)

**When should I shrink, and when should I record the answer?**

## Try from memory

Choose a problem and answer aloud before opening the file. **Add code** opens a placeholder.

| Problem | Recall question | File |
|---|---|---|
| [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Why can one duplicate require moving left several times? | [Add code](3.%20Longest%20Substring%20Without%20Repeating%20Characters.java) |
| [76. Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) | When does removing a character actually break coverage? | [Add code](76.%20Minimum%20Window%20Substring.java) |
| [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | How many replacements does the most frequent character save? | [Add code](424.%20Longest%20Repeating%20Character%20Replacement.java) |
| [567. Permutation in String](https://leetcode.com/problems/permutation-in-string/) | Why compare frequency arrays only at exactly the target length? | [Code](567.%20Permutation%20in%20String.java) |
| [643. Maximum Average Subarray I](https://leetcode.com/problems/maximum-average-subarray-i/) | Which element leaves as the next enters? | [Add code](643.%20Maximum%20Average%20Subarray%20I.java) |

<details>
<summary>Check your answers by problem</summary>

- **LC 3** — In `abba` the second b requires removing a and then the old b. Shrink until the duplicate is gone.
- **LC 76** — After decrementing, a required count has fallen below its target. Only then reduce `formed`.
- **LC 424** — Keep the most common character. Replacements needed = window length minus its highest frequency.
- **LC 567** — A permutation has exactly the target length and exactly its character frequencies.
- **LC 643** — After adding index r, remove index `r - k` when r reaches k. Divide the best sum by a double.

</details>

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Fixed size → evaluate at exactly k. Longest valid → shrink while invalid, then measure. Shortest covering → measure while valid, then shrink again.

**Walk through it**

LC 76 with target `AAB` and window `AAAB`. Removing one A leaves two, so the requirement still holds. Removing another leaves one, so `formed` drops by one.

**Check yourself**

`formed` counts distinct requirements satisfied. Compare it with the number of distinct target characters. Each pointer advances at most n times. For ordinary signed subarray sums see [prefix sums](../Hashing-Prefix-Sum/README.md).

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// LC 76, inside the loop that shrinks a valid window
char c = s.charAt(left++);
window[c]--;
if (target[c] > 0 && window[c] < target[c]) {
    formed--;
}
```

</details>

## Practice next

- [209. Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/)
- [1004. Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/)
- [438. Find All Anagrams in a String](https://leetcode.com/problems/find-all-anagrams-in-a-string/)
- [239. Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)

[Log one mistake and your next review](../../TRACKER.md) · [Save a solution](../../REVISION.md#save-a-solution)
