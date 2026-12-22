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

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|

| [LC 49](https://leetcode.com/problemset/?search=49) | Previously practiced; original code not recovered |
| [LC 128](https://leetcode.com/problemset/?search=128) | Previously practiced; original code not recovered |
| [LC 560](https://leetcode.com/problemset/?search=560) | Previously practiced; original code not recovered |
| [LC 169](https://leetcode.com/problemset/?search=169) | Previously practiced; original code not recovered |
| [LC 347](https://leetcode.com/problemset/?search=347) | Previously practiced; original code not recovered |
| [LC 238](https://leetcode.com/problemset/?search=238) | Target — pending |
| [LC 525](https://leetcode.com/problemset/?search=525) | Target — pending |
| [LC 974](https://leetcode.com/problemset/?search=974) | Target — pending |
| [LC 41](https://leetcode.com/problemset/?search=41) | Target — pending |
| [LC 697](https://leetcode.com/problemset/?search=697) | Target — pending |

Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
