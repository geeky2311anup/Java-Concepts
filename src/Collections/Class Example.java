# Java Collections Framework (JCF) – Complete Notes

## 1. Introduction to Java Collections Framework

The **Java Collections Framework (JCF)** is a collection of interfaces, classes, and utility methods used to store, manipulate, and process groups of objects dynamically.

It is available in the `java.util` package.

### Why do we need Collections?

Arrays have some limitations:
- Fixed size.
- Cannot grow or shrink dynamically.
- Limited built-in operations.
- Insertion and deletion can be inconvenient.

Collections solve these problems by providing dynamic data structures and ready-to-use methods.

### Import statement

```java
import java.util.*;
```

---

## 2. Collections Framework Hierarchy

The Java Collections Framework is mainly divided into two parts: `Collection` and `Map`.

```text
                 Iterable
                    |
                Collection
                    |
        +-----------+-----------+
        |           |           |
       List        Set        Queue
        |           |           |
    ArrayList    HashSet    PriorityQueue
    LinkedList   LinkedHashSet LinkedList
    Vector       TreeSet    ArrayDeque
        |
       Stack

                 Map
                  |
       +----------+----------+
       |          |          |
     HashMap   LinkedHashMap TreeMap
       |
    Hashtable (separate implementation)
```

**Important:**
- `List`, `Set`, and `Queue` extend the `Collection` interface.
- `Map` does NOT extend `Collection`.
- `Iterable` is the parent interface of `Collection`.
- `Collections` is a utility class, not an interface.

---

# 3. List Interface

A `List` is an ordered collection that allows duplicate elements.

### Characteristics

- Maintains insertion order.
- Allows duplicate elements.
- Supports index-based access.
- Allows multiple null values in common implementations.
- Elements can be inserted, updated, and removed using indexes.

### Common Implementations

| Class | Features |
|---|---|
| ArrayList | Dynamic array, fast random access |
| LinkedList | Doubly linked list, efficient insertion/deletion at ends |
| Vector | Synchronized dynamic array |
| Stack | Legacy LIFO stack extending Vector |

### 3.1 ArrayList

- Uses a dynamic array internally.
- Automatically increases capacity when required.
- Fast random access using indexes.
- Insertion or deletion in the middle requires shifting elements.
- Not synchronized.

```java
List<String> list = new ArrayList<>();

list.add("Apple");
list.add("Banana");
list.add("Mango");
list.add("Apple");

System.out.println(list);
System.out.println(list.get(1));
```

Output:

```text
[Apple, Banana, Mango, Apple]
Banana
```

**Time Complexity:**

| Operation | Complexity |
|---|---|
| get(index) | O(1) |
| set(index, value) | O(1) |
| add(element) | O(1) amortized |
| add(index, element) | O(n) |
| remove(index) | O(n) |
| contains(element) | O(n) |

### 3.2 LinkedList

- Internally implemented as a doubly linked list.
- Each node stores data and references to previous and next nodes.
- Implements both `List` and `Deque`.
- Efficient insertion and deletion at the beginning and end.
- Random access is slower than ArrayList.

```java
LinkedList<Integer> list = new LinkedList<>();

list.add(10);
list.add(20);
list.addFirst(5);
list.addLast(30);

System.out.println(list);

list.removeFirst();
list.removeLast();
```

Output:

```text
[5, 10, 20, 30]
```

**Time Complexity:**

| Operation | Complexity |
|---|---|
| get(index) | O(n) |
| addFirst() | O(1) |
| addLast() | O(1) |
| removeFirst() | O(1) |
| removeLast() | O(1) |
| contains() | O(n) |

### 3.3 Vector

- Similar to ArrayList.
- Dynamically resizable.
- Synchronized methods.
- Thread-safe for individual method calls.
- Generally slower than ArrayList because of synchronization overhead.

```java
Vector<Integer> v = new Vector<>();

v.add(10);
v.add(20);
v.add(30);

System.out.println(v);
```

### 3.4 Stack

- Follows LIFO (Last In First Out).
- Extends Vector.
- Legacy class.
- `Deque` implementations are generally preferred for modern stack operations.

```java
Stack<Integer> st = new Stack<>();

st.push(10);
st.push(20);
st.push(30);

System.out.println(st.peek()); // 30
System.out.println(st.pop());  // 30
System.out.println(st.empty()); // false
```

---

## 4. Important List Methods

| Method | Description |
|---|---|
| `add(e)` | Add an element at the end |
| `add(index, e)` | Insert an element at a specific index |
| `addAll(collection)` | Add all elements from another collection |
| `get(index)` | Retrieve an element |
| `set(index, e)` | Replace an element |
| `remove(index)` | Remove an element by index |
| `remove(object)` | Remove a matching element |
| `removeAll(collection)` | Remove all matching elements |
| `retainAll(collection)` | Retain only common elements |
| `indexOf(e)` | Return the first matching index |
| `lastIndexOf(e)` | Return the last matching index |
| `subList(a, b)` | Return a view from index a inclusive to b exclusive |
| `contains(e)` | Check whether an element exists |
| `containsAll(c)` | Check whether all elements exist |
| `size()` | Return the number of elements |
| `isEmpty()` | Check whether the list is empty |
| `clear()` | Remove all elements |
| `toArray()` | Convert list into an array |
| `iterator()` | Return an iterator |
| `listIterator()` | Return a bidirectional list iterator |

### Example

```java
List<Integer> list = new ArrayList<>();

list.add(10);
list.add(20);
list.add(30);

list.add(1, 15);

System.out.println(list.get(2));       // 20

list.set(2, 25);

System.out.println(list.indexOf(30));  // 3

list.remove(Integer.valueOf(15));

System.out.println(list);
```

**Important Java interview point:**

When using `remove()` with an `ArrayList<Integer>`, distinguish between removing by index and removing by value.

```java
list.remove(2);                    // Removes index 2
list.remove(Integer.valueOf(2));   // Removes value 2
```

---

# 5. Set Interface

A `Set` is a collection that does not allow duplicate elements.

### Characteristics

- Does not allow duplicate elements.
- Does not support index-based access.
- Ordering depends on implementation.
- Common implementations allow at most one null element, while TreeSet's null handling depends on its comparator and implementation.

### Common Implementations

| Class | Features |
|---|---|
| HashSet | No guaranteed iteration order |
| LinkedHashSet | Maintains insertion order |
| TreeSet | Stores elements in sorted order |

### 5.1 HashSet

- Internally backed by a hash table (implemented using a HashMap).
- Does not maintain insertion order.
- Average O(1) insertion, deletion, and lookup.
- Allows one null element.

```java
Set<Integer> set = new HashSet<>();

set.add(10);
set.add(20);
set.add(10);
set.add(30);

System.out.println(set);
```

The duplicate `10` is ignored.

### 5.2 LinkedHashSet

- Maintains insertion order.
- Does not allow duplicates.
- Uses hashing along with linked ordering.

```java
Set<Integer> set = new LinkedHashSet<>();

set.add(30);
set.add(10);
set.add(20);
set.add(10);

System.out.println(set);
```

Output:

```text
[30, 10, 20]
```

### 5.3 TreeSet

- Stores elements in sorted order.
- Internally uses a Red-Black Tree.
- Does not allow duplicates.
- Provides O(log n) insertion, deletion, and lookup.
- Supports natural ordering or a custom Comparator.

```java
Set<Integer> set = new TreeSet<>();

set.add(30);
set.add(10);
set.add(20);

System.out.println(set);
```

Output:

```text
[10, 20, 30]
```

### Useful TreeSet Methods

```java
TreeSet<Integer> set = new TreeSet<>();

set.add(10);
set.add(20);
set.add(30);
set.add(40);

set.first();       // 10
set.last();        // 40
set.lower(30);     // 20
set.higher(30);    // 40
set.floor(25);     // 20
set.ceiling(25);   // 30
set.pollFirst();   // Removes and returns 10
set.pollLast();    // Removes and returns 40
```

---

# 6. Queue Interface

A Queue is used to store elements for processing.

The standard Queue interface generally follows FIFO (First In First Out), although implementations like PriorityQueue process elements according to priority.

### Common Implementations

| Class | Features |
|---|---|
| LinkedList | FIFO queue and deque operations |
| PriorityQueue | Processes elements based on priority |
| ArrayDeque | Resizable array-based deque |

### 6.1 LinkedList as Queue

```java
Queue<Integer> q = new LinkedList<>();

q.offer(10);
q.offer(20);
q.offer(30);

System.out.println(q.peek()); // 10
System.out.println(q.poll()); // 10
System.out.println(q);
```

Output:

```text
10
10
[20, 30]
```

### 6.2 PriorityQueue

- Elements are processed according to priority.
- By default, the smallest element has the highest priority.
- Internally implemented using a binary heap.
- Does not guarantee sorted iteration order.

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();

pq.offer(30);
pq.offer(10);
pq.offer(20);

System.out.println(pq.peek()); // 10

while (!pq.isEmpty()) {
    System.out.println(pq.poll());
}
```

Output:

```text
10
10
20
30
```

For a max-heap:

```java
PriorityQueue<Integer> pq =
    new PriorityQueue<>(Collections.reverseOrder());

pq.offer(10);
pq.offer(30);
pq.offer(20);

System.out.println(pq.poll()); // 30
```

### 6.3 ArrayDeque

- Resizable array implementation of Deque.
- Supports insertion and deletion at both ends.
- Usually faster than Stack and LinkedList for stack/queue operations.
- Does not allow null elements.

```java
Deque<Integer> dq = new ArrayDeque<>();

dq.offerFirst(10);
dq.offerLast(20);
dq.offerFirst(5);

System.out.println(dq);

dq.pollFirst();
dq.pollLast();
```

### Queue Methods

| Method | Description |
|---|---|
| `add(e)` | Insert element; throws exception on failure |
| `offer(e)` | Insert element; returns false on failure |
| `remove()` | Remove head; throws exception if empty |
| `poll()` | Remove head; returns null if empty |
| `element()` | Retrieve head; throws exception if empty |
| `peek()` | Retrieve head; returns null if empty |

---

# 7. Deque Interface

Deque stands for Double Ended Queue.

It allows insertion and deletion from both ends.

```java
Deque<Integer> dq = new ArrayDeque<>();

dq.addFirst(10);
dq.addLast(20);

dq.offerFirst(5);
dq.offerLast(30);

System.out.println(dq);

dq.removeFirst();
dq.removeLast();
```

### Important Methods

| Method | Description |
|---|---|
| `addFirst(e)` | Insert at beginning |
| `addLast(e)` | Insert at end |
| `offerFirst(e)` | Insert at beginning without throwing on capacity failure |
| `offerLast(e)` | Insert at end without throwing on capacity failure |
| `removeFirst()` | Remove first element |
| `removeLast()` | Remove last element |
| `pollFirst()` | Remove first element or return null |
| `pollLast()` | Remove last element or return null |
| `peekFirst()` | View first element |
| `peekLast()` | View last element |

**Competitive programming tip:** Use `ArrayDeque` for implementing stacks, queues, and monotonic queues.

---

# 8. Map Interface

A Map stores data in key-value pairs.

### Characteristics

- Every key must be unique.
- Multiple keys can have the same value.
- Values can be accessed using keys.
- Map does not extend Collection.

### Common Implementations

| Class | Features |
|---|---|
| HashMap | No guaranteed order |
| LinkedHashMap | Maintains insertion order by default |
| TreeMap | Sorted according to keys |
| Hashtable | Legacy synchronized map |

### 8.1 HashMap

- Stores key-value pairs.
- Average O(1) insertion, deletion, and lookup.
- Does not guarantee iteration order.
- Allows one null key and multiple null values.
- Not synchronized.

```java
Map<String, Integer> map = new HashMap<>();

map.put("Apple", 10);
map.put("Banana", 20);
map.put("Mango", 30);

System.out.println(map.get("Apple")); // 10

System.out.println(map.containsKey("Banana")); // true

map.remove("Mango");
```

### 8.2 LinkedHashMap

- Maintains insertion order by default.
- Uses hashing and linked ordering.
- Can also be configured for access-order iteration, useful for LRU cache implementations.

```java
Map<Integer, String> map = new LinkedHashMap<>();

map.put(3, "C");
map.put(1, "A");
map.put(2, "B");

System.out.println(map);
```

### 8.3 TreeMap

- Stores entries sorted by keys.
- Internally uses a Red-Black Tree.
- Insertion, deletion, and lookup take O(log n).
- Does not allow null keys with natural ordering.

```java
TreeMap<Integer, String> map = new TreeMap<>();

map.put(30, "C");
map.put(10, "A");
map.put(20, "B");

System.out.println(map);

System.out.println(map.firstKey());
System.out.println(map.lastKey());
System.out.println(map.lowerKey(20));
System.out.println(map.higherKey(20));
```

### 8.4 Hashtable

- Legacy implementation of Map.
- Synchronized methods.
- Does not allow null keys or null values.
- Generally replaced by HashMap or ConcurrentHashMap in modern applications.

---

# 9. Important Map Methods

| Method | Description |
|---|---|
| `put(key, value)` | Insert or update an entry |
| `putIfAbsent(key, value)` | Insert only if key is absent or mapped to null |
| `get(key)` | Retrieve value using key |
| `getOrDefault(key, defaultValue)` | Return value or default |
| `remove(key)` | Remove an entry |
| `remove(key, value)` | Remove only if both key and value match |
| `containsKey(key)` | Check whether key exists |
| `containsValue(value)` | Check whether value exists |
| `putAll(map)` | Copy entries from another map |
| `replace(key, value)` | Replace value for an existing key |
| `replaceAll(function)` | Replace all values |
| `keySet()` | Return all keys |
| `values()` | Return all values |
| `entrySet()` | Return all key-value entries |
| `size()` | Return number of entries |
| `isEmpty()` | Check whether map is empty |
| `clear()` | Remove all entries |
| `compute(key, function)` | Recompute value for a key |
| `computeIfAbsent(key, function)` | Compute value if absent or null |
| `computeIfPresent(key, function)` | Compute value if present and non-null |
| `merge(key, value, function)` | Merge a value with an existing mapping |

### Example: Frequency Counting

```java
int[] arr = {1, 2, 2, 3, 3, 3};

Map<Integer, Integer> freq = new HashMap<>();

for (int x : arr) {
    freq.put(x, freq.getOrDefault(x, 0) + 1);
}

System.out.println(freq);
```

### Example: computeIfAbsent()

```java
Map<Integer, List<Integer>> map = new HashMap<>();

map.computeIfAbsent(1, k -> new ArrayList<>()).add(10);
map.computeIfAbsent(1, k -> new ArrayList<>()).add(20);

System.out.println(map);
```

Output:

```text
{1=[10, 20]}
```

### Iterating Over a Map

```java
Map<Integer, String> map = new HashMap<>();

map.put(1, "Java");
map.put(2, "Python");
map.put(3, "C++");

// Using entrySet
for (Map.Entry<Integer, String> entry : map.entrySet()) {
    System.out.println(entry.getKey() + " " + entry.getValue());
}

// Using keySet
for (Integer key : map.keySet()) {
    System.out.println(map.get(key));
}

// Using forEach
map.forEach((key, value) ->
    System.out.println(key + " " + value)
);
```

---

# 10. Collections Utility Class

`Collections` is a utility class that provides static methods for operating on collections.

It is different from the `Collection` interface.

```java
List<Integer> list = new ArrayList<>(
    Arrays.asList(40, 10, 30, 20)
);

Collections.sort(list);
System.out.println(list);

Collections.reverse(list);
System.out.println(list);

Collections.shuffle(list);

System.out.println(Collections.max(list));
System.out.println(Collections.min(list));

System.out.println(Collections.frequency(list, 10));

Collections.swap(list, 0, 1);

System.out.println(Collections.binarySearch(
    Arrays.asList(10, 20, 30, 40), 30
));
```

### Important Methods

| Method | Description |
|---|---|
| `sort(list)` | Sort a list |
| `reverse(list)` | Reverse a list |
| `shuffle(list)` | Randomly shuffle elements |
| `max(collection)` | Find maximum element |
| `min(collection)` | Find minimum element |
| `frequency(collection, e)` | Count occurrences |
| `swap(list, i, j)` | Swap two elements |
| `binarySearch(list, e)` | Search in a sorted list |
| `fill(list, e)` | Replace all elements |
| `copy(dest, src)` | Copy source elements into destination |
| `rotate(list, distance)` | Rotate list elements |
| `replaceAll(list, old, new)` | Replace matching elements |
| `disjoint(c1, c2)` | Check whether collections have no common elements |
| `unmodifiableList(list)` | Create an unmodifiable list view |

---

# 11. Arrays Utility Class

`Arrays` provides static methods for working with arrays.

```java
int[] arr = {5, 2, 4, 1, 3};

Arrays.sort(arr);

System.out.println(Arrays.toString(arr));

System.out.println(Arrays.binarySearch(arr, 3));

Arrays.fill(arr, 10);

int[] copy = Arrays.copyOf(arr, arr.length);
```

### Important Methods

| Method | Description |
|---|---|
| `sort(arr)` | Sort an array |
| `binarySearch(arr, key)` | Search in a sorted array |
| `toString(arr)` | Convert array into readable string |
| `fill(arr, value)` | Fill array with a value |
| `copyOf(arr, length)` | Copy array |
| `equals(a, b)` | Compare array contents |
| `deepEquals(a, b)` | Compare nested array contents |
| `asList(arr)` | Return a fixed-size list backed by an object array |
| `stream(arr)` | Create a stream from an array |

**Important:** `Arrays.asList()` returns a fixed-size list. You can update elements but cannot add or remove elements.

---

# 12. Comparable vs Comparator

Both are used for sorting objects.

### Comparable

- Defines the natural ordering of objects.
- Implemented inside the class itself.
- Uses the `compareTo()` method.

```java
class Student implements Comparable<Student> {
    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks);
    }
}
```

### Comparator

- Defines custom ordering.
- Implemented separately or using a lambda.
- Uses the `compare()` method.
- Allows multiple sorting strategies.

```java
List<Integer> list = new ArrayList<>(
    Arrays.asList(10, 30, 20)
);

list.sort((a, b) -> Integer.compare(b, a));

System.out.println(list);
```

Output:

```text
[30, 20, 10]
```

### Comparison

| Comparable | Comparator |
|---|---|
| `compareTo()` | `compare()` |
| Natural ordering | Custom ordering |
| Implemented in the class | Can be defined outside the class |
| Usually one natural order | Multiple custom orders possible |

---

# 13. Iterator and ListIterator

### Iterator

Used to traverse collections in the forward direction.

```java
List<Integer> list = new ArrayList<>(
    Arrays.asList(10, 20, 30)
);

Iterator<Integer> it = list.iterator();

while (it.hasNext()) {
    System.out.println(it.next());
}
```

Methods:

- `hasNext()` – Check whether another element exists.
- `next()` – Return the next element.
- `remove()` – Remove the last returned element.

### ListIterator

Works only with lists and supports forward and backward traversal.

```java
List<Integer> list = new ArrayList<>(
    Arrays.asList(10, 20, 30)
);

ListIterator<Integer> it = list.listIterator();

while (it.hasNext()) {
    System.out.println(it.next());
}

while (it.hasPrevious()) {
    System.out.println(it.previous());
}
```

Additional methods:

- `hasPrevious()`
- `previous()`
- `nextIndex()`
- `previousIndex()`
- `add(element)`
- `set(element)`

---

# 14. Quick Comparison of Collection Classes

| Feature | ArrayList | LinkedList | HashSet | TreeSet | HashMap |
|---|---|---|---|---|---|
| Data structure | Dynamic array | Doubly linked list | Hash table | Red-Black Tree | Hash table |
| Duplicates | Yes | Yes | No | No | Keys: No |
| Ordering | Insertion | Insertion | No guarantee | Sorted | No guarantee |
| Index access | Yes | Yes, slow | No | No | No |
| Null support | Yes | Yes | One null | Comparator-dependent | One null key |
| Average lookup | O(n) | O(n) | O(1) | O(log n) | O(1) |

---

# 15. Important Interview and Competitive Programming Tips

1. Use `ArrayList` when you need frequent index-based access.
2. Use `HashSet` when you need to eliminate duplicates or perform fast membership checks.
3. Use `TreeSet` when you need unique elements in sorted order.
4. Use `HashMap` for frequency counting and key-value mapping.
5. Use `TreeMap` when keys must remain sorted.
6. Use `PriorityQueue` for heap-based problems, scheduling, and top-K problems.
7. Use `ArrayDeque` for stack, queue, and deque operations.
8. Use `StringBuilder` when repeatedly modifying strings.
9. Use `computeIfAbsent()` when creating grouped lists or maps.
10. Use `getOrDefault()` for convenient frequency counting.
11. Use `Collections.sort()` or `list.sort()` to sort lists.
12. Use `Arrays.sort()` to sort arrays.
13. Use `Comparator.reverseOrder()` for descending ordering.
14. Remember that `PriorityQueue` iteration does not guarantee sorted order; repeatedly use `poll()` to retrieve elements in priority order.
15. Remember that HashMap and HashSet do not guarantee iteration order.

## 16. Frequently Asked Interview Questions

**Q1. Difference between Collection and Collections?**

- Collection is an interface.
- Collections is a utility class.

**Q2. Difference between ArrayList and LinkedList?**

- ArrayList uses a dynamic array and provides fast random access.
- LinkedList uses a doubly linked list and provides efficient operations at both ends.

**Q3. Why does HashSet not allow duplicates?**

HashSet uses hashing to determine whether an equivalent element already exists. Equality is determined using `hashCode()` and `equals()`.

**Q4. How does HashMap work internally?**

HashMap uses an array of buckets. It calculates a hash from the key to determine a bucket. Collisions are handled using linked nodes and, under certain conditions, tree bins.

**Q5. Difference between HashMap and Hashtable?**

- HashMap is not synchronized.
- Hashtable is synchronized.
- HashMap allows null keys and values.
- Hashtable does not allow null keys or values.

**Q6. Difference between HashSet and TreeSet?**

- HashSet provides average O(1) operations without sorted ordering.
- TreeSet maintains sorted ordering with O(log n) operations.

**Q7. Can a Map contain duplicate values?**

Yes. Map keys must be unique, but values can be duplicated.

**Q8. Is ArrayList thread-safe?**

No. ArrayList is not synchronized.

**Q9. What is fail-fast behavior?**

Many standard collection iterators are fail-fast: they may throw `ConcurrentModificationException` if the collection is structurally modified outside the iterator during iteration. This is best-effort behavior, not a synchronization guarantee.

**Q10. What is the difference between Comparable and Comparator?**

Comparable defines natural ordering through `compareTo()`, while Comparator defines custom ordering through `compare()`.

---

## 17. Quick Revision Cheat Sheet

| Requirement | Recommended Class |
|---|---|
| Dynamic array | ArrayList |
| Doubly linked list | LinkedList |
| Unique elements | HashSet |
| Unique sorted elements | TreeSet |
| Unique insertion-ordered elements | LinkedHashSet |
| Key-value storage | HashMap |
| Sorted keys | TreeMap |
| Insertion-ordered map | LinkedHashMap |
| FIFO queue | ArrayDeque / LinkedList |
| Min Heap | PriorityQueue |
| Max Heap | PriorityQueue with reverseOrder() |
| Stack | ArrayDeque |
| Double-ended queue | ArrayDeque |

**Final takeaway:** For competitive programming in Java, the most frequently used classes are `ArrayList`, `HashMap`, `HashSet`, `TreeSet`, `TreeMap`, `PriorityQueue`, `ArrayDeque`, and `StringBuilder`.
