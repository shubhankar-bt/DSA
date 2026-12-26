# Trie and prefix search

[Home](../README.md) · [Tracker](../TRACKER.md) · [How to revise](../REVISION.md)

**Do many words share the same starting characters?**

## First idea

Each step follows one character. A flag marks where a complete word ends.

**Walk through it**

Insert `car` and `cart`. The path for `ca` exists but `search("ca")` is false. The node for `car` is both a word ending and a prefix of `cart`.

**Check yourself**

Choose a fixed alphabet or a map. With constant-time child lookup, searching L characters costs O(L).

<details>
<summary>Java hint · open after your attempt</summary>

This snippet assumes the surrounding method and imports.

```java
// Exact word lookup with a map of children
Node node = root;
for (char c : word.toCharArray()) {
    node = node.children.get(c);
    if (node == null) return false;
}
return node.isWord;
```

</details>

## Practice next

- [208. Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/)
- [211. Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/)
- [212. Word Search II](https://leetcode.com/problems/word-search-ii/)

[Log one mistake and your next review](../TRACKER.md) · [Save a solution](../REVISION.md#save-a-solution)
