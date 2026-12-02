# Time Complexity Cheat Sheet

Quick revision sheet for time and space complexity of everything in these notes.

> **Extra:** everything from the other note files in one place. `n` = number of elements, `h` = tree height, `w` = max tree width, `V` = vertices, `E` = edges, `R x C` = grid size.

## 1. Time Complexity Cheat Sheet

### Growth order (best to worst)

```
O(1) < O(log n) < O(n) < O(n log n) < O(n^2) < O(n^3) < O(2^n) < O(n!)
```

| Input size n | Usually acceptable |
| --- | --- |
| up to 10 to 12 | O(n!) |
| up to 20 to 25 | O(2^n) |
| up to 500 | O(n^3) |
| up to 5,000 | O(n^2) |
| up to 10^5 to 10^6 | O(n log n) or O(n) |
| 10^9 or more | O(log n) or O(1) |

### Data structures

| Structure | Access | Search | Insert | Delete | Notes |
| --- | --- | --- | --- | --- | --- |
| Array | O(1) | O(n) | O(n) | O(n) | fixed size, sorted array search is O(log n) |
| ArrayList | O(1) | O(n) | O(1) end (amortized), O(n) middle | O(n) | `add(index)` and `remove(index)` shift elements |
| Linked List (singly, head only) | O(n) | O(n) | O(1) front, O(n) end | O(1) front, O(n) other | O(1) at end if you keep a `tail` |
| Java `LinkedList` (doubly) | O(n) | O(n) | O(1) at front / end | O(1) at front / end | middle needs O(n) to reach the node |
| Stack (`ArrayDeque`) | O(1) peek | O(n) | O(1) push | O(1) pop | LIFO |
| Queue (`ArrayDeque`) | O(1) peek | O(n) | O(1) offer | O(1) poll | FIFO |
| PriorityQueue (heap) | O(1) peek | O(n) | O(log n) offer | O(log n) poll | `remove(value)` is O(n), building a heap from n items is O(n) |
| HashMap | - | O(1) avg | O(1) avg | O(1) avg | worst case O(n) with many collisions |
| HashSet | - | O(1) avg | O(1) avg | O(1) avg | worst case O(n) with many collisions |

### Space

| Structure | Space |
| --- | --- |
| Array, ArrayList, Linked List, Stack, Queue, PriorityQueue, HashMap, HashSet | O(n) |
| 2D grid / matrix | O(R x C) |
| Recursion | O(depth of the call stack) |

### Sorting and searching

| Algorithm | Best | Average | Worst | Space | Stable |
| --- | --- | --- | --- | --- | --- |
| Selection | O(n^2) | O(n^2) | O(n^2) | O(1) | No |
| Insertion | O(n) | O(n^2) | O(n^2) | O(1) | Yes |
| Bubble | O(n) | O(n^2) | O(n^2) | O(1) | Yes |
| Merge | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes |
| Quick | O(n log n) | O(n log n) | O(n^2) | O(log n) | No |
| Recursive Bubble | O(n) | O(n^2) | O(n^2) | O(n) | Yes |
| Recursive Insertion | O(n) | O(n^2) | O(n^2) | O(n) | Yes |

| Task | Time |
| --- | --- |
| `Arrays.sort(arr)` / `Collections.sort(list)` | O(n log n) |
| `Arrays.binarySearch(arr, key)` (sorted array) | O(log n) |
| Linear search | O(n) |

### Strings

| Operation | Time |
| --- | --- |
| `s.length()`, `s.charAt(i)` | O(1) |
| `s.substring(a, b)`, `s.equals(t)`, `s.indexOf(t)` | O(n) |
| `s1 + s2` (new String is created) | O(n) |
| Building a string with `+` inside a loop | O(n^2) |
| `StringBuilder.append()` | O(1) amortized |

### Bit manipulation

| Operation | Time |
| --- | --- |
| `&`, `\|`, `^`, `~`, `<<`, `>>` | O(1) |
| Counting set bits, checking power of 2, getting / setting a bit | O(1) (counting bits one by one is O(number of bits)) |

### Linked List and Trees

| Task | Time | Space |
| --- | --- | --- |
| Traverse a linked list | O(n) | O(1) |
| Reverse a linked list | O(n) | O(1) |
| Find the middle (fast & slow) | O(n) | O(1) |
| Tree DFS (preorder / inorder / postorder) | O(n) | O(h) |
| Tree BFS (level order) | O(n) | O(w) |

### Graphs

| Algorithm | Time | Space |
| --- | --- | --- |
| DFS / BFS (adjacency list) | O(V + E) | O(V) |
| DFS / BFS on a grid | O(R x C) | O(R x C) |
| Cycle detection in directed graph (DFS) | O(V + E) | O(V) |
| Topological sort (Kahn's, BFS) | O(V + E) | O(V) |
| Dijkstra (priority queue) | O((V + E) log V) | O(V + E) |
| Bellman-Ford | O(V x E) | O(V) |
| DSU `find` / `union` (path compression + union by size) | almost O(1) amortized | O(n) |

> **Remember:**
>
> - One loop over n items -> O(n). A loop inside a loop -> usually O(n^2)
> - Halving the input each step (binary search) -> O(log n)
> - Divide in halves and process every level (merge sort) -> O(n log n)
> - Recursion that branches twice with no overlap, like the subsets problem -> O(2^n)
> - Space of recursion = depth of the call stack, not the number of calls