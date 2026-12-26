# Java Streams

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**What is the type after each step, and what triggers evaluation?**

## Revisit from practice

- Flatten nested lists, keep even numbers, square them and take three. Which operation starts evaluation?
- Find the second distinct highest value. What if every value is equal?
- Find the first non-repeating character in `swiss`. How will you preserve insertion order?

<details>
<summary>Reveal the idea, dry run and common mistake</summary>

Explain the source, each intermediate transformation and the terminal operation. With `findFirst`, return an Optional or handle absence explicitly.

**Walk through it**

`[5,5,3,2]` → distinct → `[5,3,2]` → descending sort → skip one → first is 3. With `[5,5]`, the second distinct value is absent.

**Check yourself**

For the first non-repeating character in encounter order, count in a LinkedHashMap. In `swiss`, w is the first character with count 1. `limit` is intermediate. Stateful operations like `sorted` may need the whole input before producing output.

</details>

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
Optional<Integer> second = nums.stream()
    .distinct()
    .sorted(Comparator.reverseOrder())
    .skip(1)
    .findFirst();
```

</details>

## Practice next

Find duplicates, group employees by department, partition a list and reduce a total. Explain why shared mutable state is risky with parallel streams.

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
