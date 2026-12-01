# Generic Invariance in Nested Data Structures (Nested Generics)

Java generics are **invariant**, meaning that even if one type is a subtype of another, their corresponding generic types are not subtypes of each other.

For example:

```java
ArrayList<Integer> arrayList = new ArrayList<>();

// Valid: ArrayList implements List
List<Integer> list = arrayList;

// Invalid: generic types are invariant
List<Number> numbers = new ArrayList<Integer>();
```

This rule also applies to nested generic types.

## Nested Generics

Consider `PriorityQueue<List<Integer>>` and `PriorityQueue<ArrayList<Integer>>`.

```java
// Invalid: PriorityQueue<List<Integer>> != PriorityQueue<ArrayList<Integer>>
PriorityQueue<List<Integer>> pq =
    new PriorityQueue<ArrayList<Integer>>();
```

Even though `ArrayList<Integer>` implements `List<Integer>`, `PriorityQueue<ArrayList<Integer>>` is NOT a subtype of `PriorityQueue<List<Integer>>`.

However, both of these declarations are valid:

```java
PriorityQueue<ArrayList<Integer>> pq1 =
    new PriorityQueue<>();

PriorityQueue<List<Integer>> pq2 =
    new PriorityQueue<>();
```

**Why is the second declaration valid?**

Because `List` is an interface, but interfaces can be used as generic type arguments. We are not instantiating `List`; we are simply defining the type of references that the queue can hold.

Consequently, `pq2` can hold different implementations of `List<Integer>`:

```java
pq2.add(new ArrayList<>());
pq2.add(new LinkedList<>());
```

**Important:** `PriorityQueue` requires its elements to be naturally comparable or to have a supplied `Comparator`. Since `List` does not implement `Comparable`, the example above needs a comparator to insert elements successfully.

## Key Takeaway

Generic invariance applies at every level of nesting:

```java
ArrayList<Integer> <: List<Integer>

// But:
PriorityQueue<ArrayList<Integer>>
    != PriorityQueue<List<Integer>>
```

A subtype relationship between generic type arguments does not create a subtype relationship between their enclosing generic types.
