# LinkedHashMap & LinkedHashSet

A HashMap or HashSet gives you no guarantee about iteration order, just like unordered_map. A TreeMap gives you sorted order. LinkedHashMap and LinkedHashSet sit in between: they have the same O(1) average performance as the hash versions, but they remember the order in which you inserted the elements and iterate in that order.

``` java
Map<String, Integer> hm = new HashMap<>();
Map<String, Integer> lhm = new LinkedHashMap<>();
for (String s : new String[]{"banana", "apple", "cherry"}) {
    hm.put(s, s.length());
    lhm.put(s, s.length());
}
System.out.println(hm);   // arbitrary order, e.g. {banana=6, apple=5, cherry=6}
System.out.println(lhm);  // {banana=6, apple=5, cherry=6}  (always insertion order)
```