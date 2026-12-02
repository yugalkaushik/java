# Datatypes and Containers

Strings, arrays, wrapper classes, and every container you use in DSA: ArrayList, Stack, Queue, PriorityQueue, HashMap, HashSet.


# Part 1: Datatypes

## 1. String Manipulation

- Strings are **immutable**. Once a string is created, its content can never change
- Methods like `substring`, `replace`, `toUpperCase` don't modify the original, they return a brand new string
- The original string is untouched unless you reassign the variable

```java
String s = "hello";
s.toUpperCase();        // does nothing to s, result is discarded
s = s.toUpperCase();    // reassign to keep the change
```

| Topic | Code | Meaning |
| --- | --- | --- |
| Concatenation | `a + " " + b` | + operator |
| Concatenation | `a.concat(" ").concat(b)` | concat() |
| Length | `.length()` | number of characters |
| Character access | `.charAt(index)` | char at that index (0-based) |
| Search | `.indexOf(str/char)` | first occurrence index |
| Search | `.lastIndexOf(...)` | last occurrence index |
| Search | `.contains(...)` | true/false |
| Search | `.startsWith(...)` | true/false |
| Search | `.endsWith(...)` | true/false |
| Substring | `.substring(begin)` | from begin to end of string |
| Substring | `.substring(begin, end)` | from begin up to (not including) end |
| Transform | `.toUpperCase()` | converts to uppercase |
| Transform | `.toLowerCase()` | converts to lowercase |
| Transform | `.trim()` | removes leading/trailing whitespace |
| Transform | `.replace(oldChar, newChar)` | replaces all occurrences |

### StringBuilder

- With String, every `+` creates a new string object
- Doing `+` repeatedly wastes a lot of memory and is slow
- `StringBuilder` is **mutable**, it modifies the same object in place

```java
StringBuilder sb = new StringBuilder();
for (char c : "abc".toCharArray()) {
    sb.append(c).append('-');
}
String result = sb.toString();   // "a-b-c-"
```

| Method | What it does |
| --- | --- |
| `.append(x)` | adds x to the end |
| `.toString()` | converts StringBuilder back into normal string |
| `.reverse()` | reverses the content in place |
| `.insert(index, x)` | inserts x at specific position |
| `.deleteCharAt(index)` | removes the char at that index |

### toCharArray()

- String to character array
- Converts a string into a `char[]` array
- Useful for iterating character by character

---

## 2. Arrays

- Arrays are objects
- Reference types, stored on the heap
- Fixed size once created, cannot grow or shrink

```java
int[] arr = new int[10];
```

**Default values on creation**

| Type | Default |
| --- | --- |
| numeric | 0 |
| boolean | false |
| char | '\\u0000' |
| objects | null |

**Array size / length** -> `arr.length` (not `arr.length()`)

**Setting values** -> `arr[0] = 4;`

**Array literal initialization** (size is auto-determined)

```java
int[] arr = {1, 2, 3, 4, 5};

int[] arr2;
arr2 = {1, 2, 3};              // error
arr2 = new int[]{1, 2, 3};     // correct
```

**Printing arrays**

```java
for (int i = 0; i < arr.length; i++) {
    System.out.println(arr[i]);
}

for (int num : arr) {
    System.out.println(num);
}
```

### Multi-Dimensional Arrays

**2D** (3 rows, 4 columns)

```java
int[][] matrix = new int[3][4];
matrix[0][0] = 1;
matrix[2][3] = 99;
```

```
          col0 col1 col2 col3
  row0  [  1    0    0    0 ]
  row1  [  0    0    0    0 ]
  row2  [  0    0    0   99 ]
```

**Jagged arrays** (rows of different sizes)

```java
int[][] jagged = new int[3][];
jagged[0] = new int[]{1, 2};
jagged[1] = new int[]{1, 2, 3};
jagged[2] = new int[]{1};
```

### The Arrays Utility Class

```java
import java.util.Arrays;
```

| Method | What it does |
| --- | --- |
| `Arrays.toString(arr)` | prints 1D array |
| `Arrays.deepToString(arr2D)` | prints 2D array |
| `Arrays.sort(arr)` | sorts array in place (ascending) |
| `Arrays.sort(arr, from, to)` | sorts a sub-range |
| `Arrays.binarySearch(arr, key)` | returns index (negative if not found) |
| `Arrays.equals(arr1, arr2)` | checks if two arrays have same content |
| `Arrays.fill(arr, val)` | fills entire array with a value |
| `Arrays.copyOf(arr, newLength)` | returns a resized copy |

---

## 3. Wrapper Classes

- Wrap a primitive value inside an object, so it can be used wherever an object is required
- Java's primitives (int, double, char, etc) are not objects
- Many parts of Java (ArrayList, HashMap, etc) work only with objects

| Primitive | Wrapper class |
| --- | --- |
| byte | Byte |
| short | Short |
| int | Integer |
| long | Long |
| float | Float |
| double | Double |
| char | Character |
| boolean | Boolean |

**Autoboxing** (primitive to wrapper)

```java
Integer num = 10;
```

**Unboxing** (wrapper to primitive)

```java
Integer num = 10;
int x = num;
```

Wrapper default value is `null`.

### Parsing strings to numbers

```java
int x = Integer.parseInt("123");           // String -> int
double d = Double.parseDouble("4.5");      // String -> double
```

### Converting numbers to strings

```java
String s = Integer.toString(123);
String s1 = String.valueOf(123);     // more common
```

### Useful constants

```java
Integer.MAX_VALUE   // largest int
Integer.MIN_VALUE   // smallest int
Long.MAX_VALUE

int min = Integer.MAX_VALUE;   // e.g. starting value when finding a minimum
```

**Never rely on `==` for wrapper objects, use `a.equals(b)`.**

> **Extra:** Wrapper `==` can look like it works for small numbers (-128 to 127 are cached) and then fail for bigger ones. That is why `equals()` is the safe choice.

### Wrapper class utility methods

| Method | What it does |
| --- | --- |
| `Integer.parseInt(str)` | string to int |
| `Integer.toString(num)` | int to string |
| `Integer.compare(a, b)` | compares two ints: -1 (a\<b), 0 (a==b), 1 (a>b) |
| `Integer.max(a, b)` / `Integer.min(a, b)` | bigger / smaller of two |
| `Character.isDigit(c)` | checks if char is digit |
| `Character.isLetter(c)` | checks if char is letter |
| `Character.isUpperCase(c)` / `isLowerCase(c)` | case check |
| `Boolean.parseBoolean(str)` | string to boolean |

---

# Part 2: Containers (Collections)

```
Java Collections you will use for DSA
 |-- List       -> ArrayList, LinkedList (LinkedList is in 04_Linked_List_Trees_Graphs.md)
 |-- Stack      -> Deque (ArrayDeque)
 |-- Queue      -> Queue (ArrayDeque)
 |-- Heap       -> PriorityQueue
 |-- Map        -> HashMap
 |-- Set        -> HashSet
```

> ArrayList is covered right below. LinkedList (custom and built-in) is in `04_Linked_List_Trees_Graphs.md`.

## 4. ArrayList

- Resizeable array, part of Java's Collection framework
- Unlike arrays, it can grow and shrink dynamically at runtime
- `import java.util.ArrayList;`

**Declaration**

```java
ArrayList<Integer> list = new ArrayList<>();     // empty
ArrayList<Integer> list2 = new ArrayList<>(10);  // initial capacity 10
```

> **Note:** For primitive data types use wrapper classes. ArrayList only stores objects, not primitives.

| Task | Code | Note |
| --- | --- | --- |
| Add elements | `list.add(10); list.add(20);` | adds to the end |
| Add at index | `list.add(5, 0);` | adds 5 at index 0 (inserts, shifts rest right) |
| Access | `int x = list.get(0);` | access by index, like `arr[0]` |
| Update | `list.set(0, 100);` | replaces element at index 0 with 100 |
| Remove by index | `list.remove(0);` | removes element at index 0 |
| Remove by value | `list.remove(Integer.valueOf(20));` | removes the value 20 (not index) |
| Size | `list.size();` | like `arr.length` but it is a method |
| Contains | `list.contains(10);` | true/false, checks if value exists |
| Index of | `list.indexOf(10);` | index of first occurrence, -1 if not found |
| Empty check | `list.isEmpty();` | true if size == 0 |
| Clear | `list.clear();` | removes all elements |
| Print | `System.out.println(list);` | works directly, unlike arrays |

> **Note:** Array is faster than ArrayList.

**Sorting an ArrayList**

```java
import java.util.Collections;
Collections.sort(list);                                // ascending
Collections.sort(list, Collections.reverseOrder());    // descending
```

---

## 5. Stack (using Deque)

- Stack follows **LIFO: Last In, First Out**
- The element added last is removed first

```
   push(30) -->  | 30 |  <-- top (pop removes this first)
                 | 20 |
                 | 10 |
                 +----+
```

```java
Deque<Integer> stack = new ArrayDeque<>();
```

| Task | Code |
| --- | --- |
| Add elements to top (push) | `stack.push(10); stack.push(20); stack.push(30);` |
| Access top element | `stack.peek();` |
| Remove top element | `stack.pop();` |
| Get size | `stack.size();` |
| Check if empty | `stack.isEmpty();` |
| Clear | `stack.clear();` |

**Traverse**

```java
for (Integer value : stack) {
    System.out.println(value);
}
```

---

## 6. Queue

- Queue follows **FIFO: First In, First Out**
- The element added first is removed first
- Elements are added at the **rear** and removed from the **front**

```
  front                      rear
  remove <--  [ 10 | 20 | 30 ]  <-- add
  poll()                       offer()
```

```java
Queue<Integer> queue = new ArrayDeque<>();
```

| Task | Code |
| --- | --- |
| Add elements (rear) | `queue.offer(10); queue.offer(20);` |
| Access front element | `queue.peek();` |
| Remove front element | `queue.poll();` |
| Get size | `queue.size();` |
| Check if empty | `queue.isEmpty();` |
| Clear | `queue.clear();` |

**Traverse**

```java
for (Integer value : queue) {
    System.out.println(value);
}
```

---

## 7. Priority Queue

- Priority queue removes elements according to **priority**, not insertion order
- By default, Java gives the **smallest element the highest priority** (min heap)
- Internally there is a heap
- Highest priority element is at the front

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();
```

| Task | Code |
| --- | --- |
| Add | `pq.offer(10); pq.offer(30); pq.offer(20);` |
| Access highest priority element (front) | `pq.peek();` |
| Remove front element | `pq.poll();` |
| Get size | `pq.size();` |
| Check if empty | `pq.isEmpty();` |
| Clear | `pq.clear();` |

**Traverse**

```java
for (Integer value : pq) {
    System.out.println(value);
}
```

**Max-heap**

```java
PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
```

---

## 8. Hash Maps

- Stores key-value pairs
- Keys are unique and values can repeat
- Backed by a hash table
- No ordering guarantee
- Average case O(1)

```java
Map<String, Integer> map = new HashMap<>();
```

### Methods

| Method | What it does |
| --- | --- |
| `map.put(key, value)` | inserts or overwrites |
| `map.get(key)` | returns value or null |
| `map.containsKey(key)` | true if key exists in map |
| `map.containsValue(value)` | true if any key maps to this value |
| `map.remove(key)` | delete entry by key, returns removed value |
| `map.remove(key, value)` | delete entry only if key maps to exactly this value |
| `map.size()` | no. of key value pairs |
| `map.isEmpty()` | true if map has zero entries |
| `map.clear()` | delete all entries |
| `map.keySet()` | view of all keys |
| `map.values()` | view of all values |
| `map.entrySet()` | view of all key-value pairs |
| `map.forEach((k, v) -> System.out.println(k + "=" + v));` | loop over all entries |
| `map.putIfAbsent(key, value)` | inserts only if key doesn't already exist |
| `map.getOrDefault(key, default)` | get the value, or the default if key is missing (handy for counting) |

### Iterating a map

**Iterate keys**

```java
for (int key : map.keySet()) { }
```

**Iterate values**

```java
for (int val : map.values()) { }
```

**Iterate key + value together**

```java
for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
    int k = entry.getKey();
    int v = entry.getValue();
}
```

---

## 9. HashSet

- Stores **unique elements only**
- No insertion order guaranteed
- Allows one null element

```java
HashSet<Integer> set = new HashSet<>();
```

| Method | What it does |
| --- | --- |
| `set.add(10);` | add element |
| `set.remove(10);` | remove element |
| `set.contains(10);` | check existence, O(1) |
| `set.size();` | no. of elements |
| `set.isEmpty();` | check if set is empty |
| `set.clear();` | clears set |
| `for (int x : set) { }` | iteration (unordered) |

> **Extra:** HashMap vs HashSet
>
> - HashMap stores key -> value pairs
> - HashSet stores only unique values (no value attached)