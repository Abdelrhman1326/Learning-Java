# Java Collections for C++ STL Users
 
## 1. STL → Java cheat sheet
 
| C++ STL | Java | Notes |
|---|---|---|
| `vector<T>` | `ArrayList<T>` | Default choice |
| `list<T>` | `LinkedList<T>` | Rarely needed |
| `deque<T>` | `ArrayDeque<T>` | Also your `stack` and `queue` |
| `stack<T>` | `ArrayDeque<T>` | Avoid legacy `Stack` class |
| `queue<T>` | `ArrayDeque<T>` / `LinkedList<T>` | |
| `priority_queue<T>` | `PriorityQueue<T>` | **Min-heap** by default (C++ is max-heap) |
| `set<T>` | `TreeSet<T>` | Sorted |
| `unordered_set<T>` | `HashSet<T>` | |
| `map<K,V>` | `TreeMap<K,V>` | Sorted |
| `unordered_map<K,V>` | `HashMap<K,V>` | |
| `multiset` / `multimap` | none | Use `Map<K, Integer>` counts or `Map<K, List<V>>` |
| (insertion-ordered) | `LinkedHashMap` / `LinkedHashSet` | No C++ equivalent |
 
## Key differences from C++
 
- Collections hold **objects only**: `List<Integer>`, never `List<int>`. Java auto-boxes/unboxes `int` ↔ `Integer`.
- You usually declare by **interface** and construct the implementation: `List<Integer> v = new ArrayList<>();`
- Everything is a reference, so there's no copying unless you copy explicitly: `new ArrayList<>(other)`.
- Use `.equals()` to compare objects, not `==`. `Integer a = 1000, b = 1000; a == b` is `false`!
- Import with `import java.util.*;`