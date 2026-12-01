# Iteration in Java: What Is Iterable and What Isn't?

In Java, the enhanced `for` loop works with:

- Arrays
- Objects whose type implements `Iterable<T>`

```java
for (int value : array) { ... }

for (String value : collection) { ... }
```

The key distinction is that **arrays are supported separately**; they do not implement `Iterable`.

## 1. What Can We Iterate Over?

The main collection types are iterable because `Collection<E>` extends `Iterable<E>`.

| Type | Iterable? | Iteration order |
|---|---|---|
| `ArrayList` / `List` | Yes | List order |
| `LinkedList` | Yes | List order |
| `HashSet` | Yes | No guaranteed order |
| `LinkedHashSet` | Yes | Insertion order |
| `TreeSet` | Yes | Sorted order |
| `PriorityQueue` | Yes | Iterator does **not** guarantee priority order |
| Arrays (`int[]`, `String[]`, etc.) | Enhanced `for` works | Array index order |
| `HashMap` / `TreeMap` | No, not directly | Use a view (see below) |

Example:

```java
List<Integer> list = new ArrayList<>(List.of(3, 1, 5));

for (int value : list) {
    System.out.println(value);
}
```

## 2. Maps: Iterate Over a View

A `Map<K, V>` does not implement `Iterable`, so this is invalid:

```java
for (var entry : map) { } // Does not compile
```

Instead, use one of its collection views:

### Keys — `keySet()`

Returns a `Set<K>` containing the keys.

```java
for (Integer key : map.keySet()) {
    System.out.println(key);
}
```

### Values — `values()`

Returns a `Collection<V>` containing the values.

```java
for (String value : map.values()) {
    System.out.println(value);
}
```

### Entries — `entrySet()`

Returns a `Set<Map.Entry<K, V>>` containing key-value pairs. Use this when you need both.

```java
for (Map.Entry<Integer, String> entry : map.entrySet()) {
    System.out.println(entry.getKey() + ": " + entry.getValue());
}
```

These are **views backed by the map**, not independent copies. Changes to the map are reflected in the views.

## 3. Other Common Non-Iterable Types

### `String`

A `String` does not implement `Iterable<Character>`, so you cannot use an enhanced `for` loop directly on it.

Use `charAt()` with an index:

```java
String word = "Java";

for (int i = 0; i < word.length(); i++) {
    char ch = word.charAt(i);
    System.out.println(ch);
}
```

For Unicode code points (including characters represented by surrogate pairs), use `codePoints()`:

```java
word.codePoints().forEach(System.out::println);
```

### `Stream<T>`

A `Stream<T>` is not `Iterable`, but it provides operations such as `forEach()`:

```java
list.stream().forEach(System.out::println);
```

A stream is designed for a pipeline of operations and can be consumed only once.

If you specifically need an `Iterator`, use:

```java
Iterator<Integer> iterator = list.stream().iterator();
```

### `Iterator<T>`

An `Iterator<T>` is not itself `Iterable`. It is the object used to traverse an iterable source:

```java
Iterator<Integer> iterator = list.iterator();

while (iterator.hasNext()) {
    System.out.println(iterator.next());
}
```

- `Iterable` provides an `iterator()`.
- `Iterator` performs the traversal using `hasNext()` and `next()`.

## 4. Quick Reference

| You have | What to use |
|---|---|
| `List`, `Set`, `Queue`, or another `Collection` | Enhanced `for` or `iterator()` |
| Array | Enhanced `for` or an indexed loop |
| `Map` keys | `map.keySet()` |
| `Map` values | `map.values()` |
| `Map` key-value pairs | `map.entrySet()` |
| `String` characters | `charAt()` with an indexed loop |
| `Stream` elements | Stream operations such as `forEach()` |
| `Iterator` | `while (iterator.hasNext())` |

**Remember:** `Iterable` is the contract that allows an object to provide an `Iterator`. Collections implement it; maps do not. For a map, choose the view (`keySet`, `values`, or `entrySet`) that matches what you need to traverse.
