# Hashing and prefix sums

## Recognize
Frequency, membership, complement or arbitrary signed subarray sum.

## Recall the invariant
Store earlier prefix frequencies; query sum-k before recording current sum.

## Dry run
[1,1,1], k=2: prefix 0,1,2,3; matches at 2 and 3.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
Map<Integer,Integer> freq = new HashMap<>();
freq.put(0,1);
int sum=0, ans=0;
for(int x:a){sum+=x; ans+=freq.getOrDefault(sum-k,0); freq.merge(sum,1,Integer::sum);}
```

## Common mistakes / interview notes
For longest consecutive start only at numbers without predecessor. HashMap average O(1).

## Problems — open a file to revise or add code
| Problem | Status |
|---|---|
| [49. Group Anagrams](49.%20Group%20Anagrams.java) | Practiced — code pending |
| [128. Longest Consecutive Sequence](128.%20Longest%20Consecutive%20Sequence.java) | Practiced — code pending |
| [560. Subarray Sum Equals K](560.%20Subarray%20Sum%20Equals%20K.java) | Practiced — code pending |
| [169. Majority Element](169.%20Majority%20Element.java) | Practiced — code pending |
| [347. Top K Frequent Elements](347.%20Top%20K%20Frequent%20Elements.java) | Practiced — code pending |
| [238. Product of Array Except Self](https://leetcode.com/problemset/?search=238) | Target — pending |
| [525. Contiguous Array](https://leetcode.com/problemset/?search=525) | Target — pending |
| [974. Subarray Sums Divisible by K](https://leetcode.com/problemset/?search=974) | Target — pending |
| [41. First Missing Positive](https://leetcode.com/problemset/?search=41) | Target — pending |
| [697. Degree of an Array](https://leetcode.com/problemset/?search=697) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
