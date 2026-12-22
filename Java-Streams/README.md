# Java Streams interview practice

## Recognize
Declarative transformations, grouping, reduction.

## Recall the invariant
Intermediate operations lazy; terminal triggers traversal.

## Dry run
filter even -> map square -> limit(3) stops after three matches.

## Java recall template (reference, not a submitted solution)
Fragments assume appropriate imports, variables and surrounding class; write from memory before viewing.

```java
Map<String,Long> counts=items.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
```

## Common mistakes / interview notes
Practiced: flatten/filter/square/limit; second highest distinct; frequency map. Next: duplicates, grouping employees, partition, reduce, collectors, parallel safety.

## Original committed solutions
No original source committed in this folder yet.

## Practice tracker
| Problem | Status |
|---|---|




Recall drill: explain the invariant, dry-run an edge case, code without notes, then compare. Record time and next review in the root tracker.
