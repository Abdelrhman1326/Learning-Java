# Java Collections Tutorial: Arrays, Containers, Methods & Streams

## 1. Arrays vs collections

**Plain array**: fixed size, can hold primitives, has `.length` (a field, not a method):
```java
int[] a = new int[5];              // zeros
int[] b = {3, 1, 2};
int[][] grid = new int[3][4];
System.out.println(b.length);
```

**Collection**: resizable, objects only, has `.size()`:
```java
List<Integer> v = new ArrayList<>();
v.add(3);
```

`java.util.Arrays` is your `<algorithm>` for arrays:
```java
Arrays.sort(b);                    // sort
Arrays.sort(b, 0, 2);              // sort range [0,2)
Arrays.fill(a, -1);
Arrays.toString(b);                // "[1, 2, 3]" (printing b directly gives garbage)
Arrays.deepToString(grid);         // for 2D
Arrays.equals(a, b);
Arrays.binarySearch(b, 2);         // array must be sorted
int[] c = Arrays.copyOf(b, 10);    // copy, padded with zeros
int[] d = Arrays.copyOfRange(b, 1, 3);
```
Sorting an object array in reverse requires boxed types: `Integer[] x; Arrays.sort(x, Collections.reverseOrder());`

## 2. Converting between them

```java
// Integer[] -> List
Integer[] arr = {1, 2, 3};
List<Integer> l1 = Arrays.asList(arr);               // fixed-size VIEW (can't add/remove)
List<Integer> l2 = new ArrayList<>(Arrays.asList(arr)); // real, resizable copy
List<Integer> l3 = List.of(1, 2, 3);                 // immutable

// int[] -> List<Integer>  (primitives need boxing)
int[] p = {1, 2, 3};
List<Integer> a = Arrays.stream(p).boxed().toList();
a.add(4);   // UnsupportedOperationException (unmodifiable)
// or
List<Integer> b = Arrays.stream(p).boxed().collect(Collectors.toList());
b.add(4);   // works (in practice you get an ArrayList)

// List<Integer> -> Integer[]
Integer[] arr2 = l2.toArray(new Integer[0]);

// List<Integer> -> int[]
int[] p2 = l2.stream().mapToInt(Integer::intValue).toArray();
// it's also equivalent to:
int[] p2 = l2.stream().mapToInt(i -> i.intValue()).toArray();

// Set <-> List
Set<Integer> s = new HashSet<>(l2);
List<Integer> l5 = new ArrayList<>(s);
```
`Arrays.asList(intArray)` does **not** give `List<Integer>`. It gives a `List<int[]>` with one element, which is a common trap.

## 3. The containers and their methods

### ArrayList (vector)
```java
List<Integer> v = new ArrayList<>();
v.add(5);              // push_back
v.add(0, 9);           // insert at index
v.get(i);              // v[i]
v.set(i, 7);           // v[i] = 7
v.size();  v.isEmpty();
v.remove(0);           // remove by INDEX
v.remove(Integer.valueOf(5)); // remove by VALUE (the overload trap!)
v.contains(5);  v.indexOf(5);
v.clear();
v.addAll(other);
v.subList(1, 3);       // view of [1,3)
Collections.sort(v);   // or v.sort(null);
```

Unlike primitive arrays, `ArrayList` has no literal syntax like `{1, 2, 3}`. It is a class, so we create it
with a constructor. To start it with values, we pass an existing collection to the constructor and the
elements are copied into the new list.

The `ArrayList` constructor accepts any `Collection` (a `List`, `Set`, `Deque`, ...), not only another `ArrayList`.

To initialize with values, pass them to `List.of()` (an immutable list) and give that to the constructor:
```java
ArrayList<Integer> arrayList = new ArrayList<>(List.of(1, 2, 3));

// the constructor can also take another ArrayList, which makes an independent copy:
ArrayList<Integer> copy = new ArrayList<>(arrayList);

// to convert a primitive array, box it into a stream, turn it into a list, then pass it to the constructor:
int[] array = {1, 2, 3, 4, 5};
ArrayList<Integer> secondCopy = new ArrayList<>(Arrays.stream(array).boxed().toList());
```
The lists returned by `List.of()` and `.toList()` are immutable, but that doesn't matter here: the
`ArrayList` copies their elements into its own storage, so the result can be modified freely.


### ArrayDeque (deque / stack / queue)
```java
Deque<Integer> d = new ArrayDeque<>();
d.addFirst(1);  d.addLast(2);        // push_front / push_back
d.pollFirst();  d.pollLast();        // pop and return (null if empty)
d.peekFirst();  d.peekLast();        // front() / back()

// as stack
d.push(1);  d.pop();  d.peek();

// as queue
Queue<Integer> q = new ArrayDeque<>();
q.offer(1);  q.poll();  q.peek();
```
`poll`/`peek` return `null` on empty. `remove`/`pop`/`element` throw an exception. `ArrayDeque` doesn't allow `null` elements.

### PriorityQueue
```java
PriorityQueue<Integer> minH = new PriorityQueue<>();
PriorityQueue<Integer> maxH = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[0] - y[0]); // custom comparator

pq.offer(3);  pq.poll();  pq.peek();  pq.size();
```
Prefer `Integer.compare(x[0], y[0])` over subtraction, which can overflow.

### HashSet / TreeSet
```java
Set<Integer> s = new HashSet<>();
s.add(3);               // returns false if already present
s.contains(3);  s.remove(3);  s.size();

TreeSet<Integer> t = new TreeSet<>();
t.first();  t.last();
t.floor(5);    // greatest <= 5     (like upper_bound - 1)
t.ceiling(5);  // smallest  >= 5    (like lower_bound)
t.lower(5);    // greatest <  5
t.higher(5);   // smallest  >  5
t.pollFirst();
t.headSet(5);  t.tailSet(5);   // range views
```
These return `null` if nothing matches.

### HashMap / TreeMap
```java
Map<String, Integer> m = new HashMap<>();
m.put("a", 1);                       // m["a"] = 1
m.get("a");                          // null if missing (no auto-insert like C++ operator[])
m.getOrDefault("z", 0);
m.containsKey("a");  m.containsValue(1);
m.remove("a");
m.putIfAbsent("b", 5);

// counting idiom (replaces m[x]++)
m.merge("a", 1, Integer::sum);
m.computeIfAbsent("k", k -> new ArrayList<>()).add(3);  // multimap idiom

// iteration
for (Map.Entry<String,Integer> e : m.entrySet())
    System.out.println(e.getKey() + " " + e.getValue());
for (String k : m.keySet()) {...}
for (int v : m.values()) {...}

TreeMap<Integer,String> tm = new TreeMap<>();
tm.firstKey();  tm.lastKey();
tm.floorKey(5);  tm.ceilingKey(5);
tm.firstEntry();  tm.pollFirstEntry();
```

## 4. Iteration and algorithms

```java
for (int x : v) {...}                    // range-for
v.forEach(x -> System.out.print(x));     // lambda

Iterator<Integer> it = v.iterator();     // needed to erase while iterating
while (it.hasNext()) if (it.next() % 2 == 0) it.remove();
v.removeIf(x -> x % 2 == 0);             // simpler
```
Removing inside a for-each loop throws `ConcurrentModificationException`.

**`Collections` utility class** (your `<algorithm>` for collections):
```java
Collections.sort(v);                         Collections.sort(v, comparator);
Collections.reverse(v);                      Collections.shuffle(v);
Collections.max(v);  Collections.min(v);
Collections.swap(v, i, j);
Collections.binarySearch(v, key);
Collections.frequency(v, x);                 // count
Collections.unmodifiableList(v);
```

**Comparators** (like custom `operator<`):
```java
v.sort(Comparator.reverseOrder());
people.sort(Comparator.comparing(Person::getAge)
                      .thenComparing(Person::getName));
```

## 5. Stream API

A stream is a **pipeline**: source → intermediate ops (lazy) → terminal op (triggers execution). It doesn't modify the source, which is similar to C++20 ranges.

```java
List<Integer> nums = List.of(5, 2, 8, 1, 9, 3);

List<Integer> result = nums.stream()          // source
    .filter(x -> x > 2)                       // keep > 2
    .map(x -> x * 2)                          // transform
    .sorted()                                 // sort
    .collect(Collectors.toList());            // terminal: [6, 10, 16, 18]
```

**Creating streams**
```java
list.stream();   set.stream();   Arrays.stream(arr);
Stream.of(1, 2, 3);
IntStream.range(0, 5);          // 0..4
IntStream.rangeClosed(1, 5);    // 1..5
```

**Intermediate ops**: `filter`, `map`, `mapToInt`, `flatMap`, `distinct`, `sorted`, `limit`, `skip`, `boxed`, `peek`

**Terminal ops**
```java
.collect(Collectors.toList())    // or .toList() (Java 16+)
.forEach(System.out::println)
.count()
.sum()  .average()  .max()  .min()   // on IntStream (max/min/average return Optional)
.reduce(0, Integer::sum)             // like std::accumulate
.anyMatch(x -> x > 5)  .allMatch(...)  .noneMatch(...)
.findFirst()                         // Optional
.toArray()
```

**Primitive streams**: `IntStream`, `LongStream`, `DoubleStream` avoid boxing:
```java
int sum = nums.stream().mapToInt(Integer::intValue).sum();
int[] squares = IntStream.rangeClosed(1, 5).map(x -> x * x).toArray();
double avg = Arrays.stream(new int[]{1,2,3}).average().orElse(0);
```

**Collectors**
```java
Collectors.toSet()
Collectors.joining(", ")                                   // "a, b, c"
Collectors.groupingBy(String::length)                      // Map<Integer, List<String>>
Collectors.groupingBy(w -> w.charAt(0), Collectors.counting())
Collectors.toMap(w -> w, String::length)
Collectors.partitioningBy(x -> x % 2 == 0)                 // Map<Boolean, List<>>
```

**Optional**: results like `max()` and `findFirst()` may be empty:
```java
int m = nums.stream().max(Integer::compare).get();           // throws if empty
int m2 = nums.stream().mapToInt(i -> i).max().orElse(-1);    // safe default
```

**Example** (word frequency):
```java
Map<String, Long> freq = Arrays.stream("a b a c b a".split(" "))
    .collect(Collectors.groupingBy(w -> w, Collectors.counting()));
// {a=3, b=2, c=1}
```

## Gotchas
1. `list.remove(int)` removes by index; `list.remove(Object)` removes by value.
2. Compare boxed values with `.equals()`.
3. `Arrays.asList` and `List.of` can't be resized, and `List.of` can't be modified at all.
4. Custom classes used in `HashSet`/`HashMap` need `equals()` and `hashCode()`. For `TreeSet`/`TreeMap`/`PriorityQueue`, implement `Comparable` or pass a `Comparator`.
5. Streams can only be consumed once.
6. Boxing `Integer` has real overhead, so use primitive arrays or `IntStream` in performance-critical code.
