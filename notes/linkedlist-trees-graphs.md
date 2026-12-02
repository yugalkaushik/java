# Linked List, Trees and Graphs

Custom and built-in linked list, binary tree traversals, graph basics, BFS / DFS, shortest paths, topological sort and DSU.

# Part 1: Linked List

## 1. Linked List Basics

- A chain of **nodes**. Each node stores a value and a reference to the next node
- Nodes are **not** stored next to each other in memory (unlike arrays)
- No random access: to reach index `i`, you walk from the head
- Insert / delete at the front is fast, no shifting of elements needed
- The last node points to `null`

```
 head
   |
   v
 +-----+------+    +-----+------+    +-----+------+
 | 10  | next | -> | 20  | next | -> | 30  | next | -> null
 +-----+------+    +-----+------+    +-----+------+
```

### Types

| Type | Idea |
| --- | --- |
| Singly | each node has `next` only (used in these notes) |
| Doubly | each node has `next` and `prev` |
| Circular | last node points back to the head |

### Array vs Linked List

| Operation | Array / ArrayList | Linked List |
| --- | --- | --- |
| Access by index | O(1) | O(n) |
| Insert / delete at front | O(n) | O(1) |
| Insert / delete at end | O(1) amortized (ArrayList) | O(n) with only `head` |
| Insert / delete in middle | O(n) | O(n) to find + O(1) to link |
| Extra memory | none | one reference per node |

---

## 2. Node Class (User Defined)

Singly linked list. Each node contains two things:

- `val` -> stores the data
- `next` -> stores reference to next node

```java
class Node {
    int val;       // data
    Node next;     // reference to next node

    Node(int val) {
        this.val = val;
        this.next = null;
    }
}
```

> DSA problems (LeetCode style) call this `ListNode`. Same thing, different name.

---

## 3. Building a List by Hand and Traversal

**Create nodes** (not connected yet)

```java
Node first  = new Node(10);
Node second = new Node(20);
Node third  = new Node(30);
```

```
Currently, not connected:   10 -> null    20 -> null    30 -> null
```

**Connect nodes**

```java
first.next  = second;
second.next = third;
```

**Make head**

```java
Node head = first;
```

```
Now:    head
          |
          v
         10 -> 20 -> 30 -> null
```

**Shortcut: creating a list using head**

```java
Node head = new Node(10);
head.next = new Node(20);
head.next.next = new Node(30);
```

### Traversal (the most important loop)

```java
Node current = head;
while (current != null) {
    System.out.println(current.val);
    current = current.next;
}
```

---

## 4. Custom LinkedList Class (Full Structure)

Wrap the nodes inside a class so the list manages `head` and `size` for you.

### Skeleton

```java
class MyLinkedList {
    private Node head;   // first node
    private int size;    // number of nodes

    // Basic info:      size(), isEmpty()
    // Insert:          addFirst(), addLast(), addAt()
    // Access / search: get(), indexOf(), contains()
    // Delete:          removeFirst(), removeLast(), removeAt(), removeValue()
    // Utility:         reverse(), display(), clear()
}
```

### Full code

```java
class MyLinkedList {
    private Node head;
    private int size;

    // ---------- Basic info ----------
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    // ---------- Insert ----------
    public void addFirst(int val) {              // O(1)
        Node n = new Node(val);
        n.next = head;
        head = n;
        size++;
    }

    public void addLast(int val) {               // O(n)
        Node n = new Node(val);
        if (head == null) {
            head = n;
        } else {
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }
        size++;
    }

    public void addAt(int index, int val) {      // O(n)
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("Index: " + index);
        if (index == 0) { addFirst(val); return; }

        Node prev = head;
        for (int i = 0; i < index - 1; i++) prev = prev.next;   // stop at node BEFORE index

        Node n = new Node(val);
        n.next = prev.next;     // 1) new node points to the rest
        prev.next = n;          // 2) previous node points to new node
        size++;
    }

    // ---------- Access / search ----------
    public int get(int index) {                  // O(n)
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index);
        Node cur = head;
        for (int i = 0; i < index; i++) cur = cur.next;
        return cur.val;
    }

    public int indexOf(int val) {                // O(n), -1 if not found
        Node cur = head;
        int i = 0;
        while (cur != null) {
            if (cur.val == val) return i;
            cur = cur.next;
            i++;
        }
        return -1;
    }

    public boolean contains(int val) { return indexOf(val) != -1; }

    // ---------- Delete ----------
    public int removeFirst() {                   // O(1)
        if (head == null) throw new RuntimeException("List is empty");
        int val = head.val;
        head = head.next;
        size--;
        return val;
    }

    public int removeLast() {                    // O(n)
        if (head == null) throw new RuntimeException("List is empty");
        if (head.next == null) return removeFirst();   // only one node

        Node cur = head;
        while (cur.next.next != null) cur = cur.next;  // stop at second last
        int val = cur.next.val;
        cur.next = null;
        size--;
        return val;
    }

    public int removeAt(int index) {             // O(n)
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index);
        if (index == 0) return removeFirst();

        Node prev = head;
        for (int i = 0; i < index - 1; i++) prev = prev.next;
        int val = prev.next.val;
        prev.next = prev.next.next;              // skip the node
        size--;
        return val;
    }

    public boolean removeValue(int val) {        // removes first match
        if (head == null) return false;
        if (head.val == val) { head = head.next; size--; return true; }

        Node cur = head;
        while (cur.next != null && cur.next.val != val) cur = cur.next;
        if (cur.next == null) return false;      // not found
        cur.next = cur.next.next;
        size--;
        return true;
    }

    // ---------- Utility ----------
    public void reverse() {                      // O(n)
        Node prev = null, cur = head;
        while (cur != null) {
            Node next = cur.next;    // 1) save next
            cur.next = prev;         // 2) flip pointer
            prev = cur;              // 3) move prev
            cur = next;              // 4) move cur
        }
        head = prev;
    }

    public void display() {
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.val + " -> ");
            cur = cur.next;
        }
        System.out.println("null");
    }

    public void clear() { head = null; size = 0; }
}
```

### Using it

```java
MyLinkedList list = new MyLinkedList();
list.addLast(10);
list.addLast(20);
list.addLast(30);
list.addFirst(5);       // 5 -> 10 -> 20 -> 30 -> null
list.addAt(2, 15);      // 5 -> 10 -> 15 -> 20 -> 30 -> null
list.removeAt(1);       // 5 -> 15 -> 20 -> 30 -> null
list.reverse();         // 30 -> 20 -> 15 -> 5 -> null
list.display();
```

### Complexity summary

| Method | Time |
| --- | --- |
| `addFirst`, `removeFirst`, `size`, `isEmpty` | O(1) |
| `addLast`, `removeLast` | O(n) (O(1) if you also keep a `tail`) |
| `addAt`, `removeAt`, `get`, `indexOf`, `removeValue` | O(n) |
| `reverse`, `display` | O(n) |

### Insert / delete pointer rules

```
Insert X after P:     X.next = P.next;   P.next = X;       (order matters!)
Delete node after P:  P.next = P.next.next;
Insert at front:      X.next = head;     head = X;
```

---

## 5. Common Linked List Patterns

**Dummy node** -> a fake node placed before the head, so inserting/deleting at the head needs no special case.

```java
Node dummy = new Node(0);
dummy.next = head;
// ... work using dummy ...
return dummy.next;    // new head
```

**Fast & slow pointers** -> slow moves 1 step, fast moves 2 steps.

```java
Node slow = head, fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}
// slow is now at the middle
```

Used for: finding the middle, cycle detection, nth node from the end.

> **Note:** For fast & slow pointer, use a dummy node when you need to modify the linked list, else just for traversal use head directly.

**Always check before `.next`:** `cur != null` before `cur.next`, and `cur.next != null` before `cur.next.next`. This avoids `NullPointerException`.

---

## 6. Java's Built-in LinkedList (java.util.LinkedList)

Use this in real projects. Write your own (the sections above) to understand it and for interviews. The built-in one is a **doubly** linked list.

- Stores elements as **nodes** connected to each other
- Unlike ArrayList, elements are not required to be stored next to each other in memory
- No direct random access like an array. Accessing an element by index requires traversing the list
- Adding / removing at the beginning or end is efficient

```java
import java.util.LinkedList;

LinkedList<Integer> list = new LinkedList<>();
```

| Task | Code |
| --- | --- |
| Add elements (end) | `list.add(10); list.add(20);` |
| Add at index | `list.add(1, 15);` |
| Add to front | `list.addFirst(5);` |
| Add to end | `list.addLast(40);` |
| Access element | `list.get(1);` |
| Get front | `list.getFirst();` |
| Get last | `list.getLast();` |
| Update element | `list.set(1, 20);` |
| Remove by index | `list.remove(1);` |
| Remove by value | `list.remove(Integer.valueOf(30));` |
| Remove first | `list.removeFirst();` |
| Remove last | `list.removeLast();` |
| Size | `list.size();` |
| Check empty | `list.isEmpty();` |
| Clear | `list.clear();` |

**Traverse**

```java
for (Integer value : list) {
    System.out.println(value);
}
```

> **Extra:** ArrayList vs LinkedList
>
> - ArrayList: fast access by index, slower to insert/remove in the middle
> - LinkedList: fast add/remove at front or end, slow access by index

---

# Part 2: Trees

## 7. Binary Tree

- Tree data structure where each node can have **at most two children**: left child and right child

```
        1
       / \
      2   3
     / \
    4   5
```

**Binary tree node in Java**

```java
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}
    TreeNode(int val) {
        this.val = val;
    }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
```

---

## 8. BFS - Breadth First Search - Level Order (Tree)

- Explores nodes based on their distance from root
- First -> root, second -> its children, then -> its grandchildren, and so on
- Use a **Queue (FIFO)**, the first node added should be processed first

```
        3        <- level 1
       / \
      9   20     <- level 2
         /  \
        15   7   <- level 3
```

**Level separation** -> At the start of each level, queue size tells how many nodes belong to the current level. Process those nodes while adding their children for the next level.

**Pattern** -> Queue -> process current level -> add children -> repeat

**Complexity**

- TC -> O(n), every node is visited once
- SC -> O(w), max no. of nodes at any level

Tree + level-by-level -> **BFS + Queue**

**Core pattern**

```
root
  v
put root in queue
while queue is not empty:
    size = queue.size();
    process exactly size nodes
        remove node from queue
        process node
        add left child / add right child
```

---

## 9. DFS - Depth First Search (Tree)

- Explores a tree by going as deep as possible before coming back (backtracking)

```
        1
       / \
      2   3        1 -> 2 -> 4 -> back -> 5 -> back -> 3
     / \
    4   5
```

- Uses recursion, the function call stack acts as the stack

**Pattern**

```
function DFS(node):
    if node is null:
        return
    process node
    DFS(node.left)
    DFS(node.right)
```

### Three important DFS traversals

| 1. Preorder | 2. Inorder | 3. Postorder |
| --- | --- | --- |
| Root -> Left -> Right | Left -> Root -> Right | Left -> Right -> Root |
| process(node) | DFS(left) | DFS(left) |
| DFS(left) | process(node) | DFS(right) |
| DFS(right) | DFS(right) | process(node) |

- TC -> O(n)
- SC -> O(h) (h = height of tree)

---

# Part 3: Graphs

## 10. Graph Basics

A graph consists of:

- **Vertices / Nodes** -> the objects
- **Edges** -> connections between objects

```
   0 ------ 1        Nodes -> 0, 1, 2, 3
   |        |         Edges -> 0-1, 0-2, 1-3, 2-3
   2 ------ 3
```

Graphs can have:

- cycles
- multiple connections
- disconnected components
- no root

**Undirected graph** -> connections work both ways

```
0 ------ 1        0 -> 1  and  1 -> 0
```

**Directed graph** -> connection has a direction

```
0 ------> 1       0 -> 1  but  1 -/-> 0
```

**Weighted graph** -> edges carry a cost **Unweighted graph** -> edges don't carry a cost

**Degree** -> no. of edges at a node

---

## 11. DFS on a Grid / Graph

Go as deep as possible in one direction, then backtrack.

**Basic structure**

```java
void dfs(int r, int c) {
    if (outOfBound || visited[r][c]) return;
    visited[r][c] = true;
    dfs(r + 1, c);   // down
    dfs(r - 1, c);   // up
    dfs(r, c + 1);   // right
    dfs(r, c - 1);   // left
}
```

**When to use visited** -> when you need to remember which cells you have already explored.

**When to avoid visited** -> if you can safely modify the input to mark a cell as processed, you can avoid visited.

---

## 12. BFS (Graph)

- Visit the closest nodes first, then move farther away
- BFS -> **Queue**

**Pattern**

```
Start node
   v
Put in Queue
   v
Remove from Queue
   v
Visit its neighbours
   v
Put unvisited neighbors in Queue
   v
Repeat
```

**Steps**

1. Create Queue
2. Create visited\[\]
3. Put starting node in Queue
4. Mark starting node visited
5. While Queue is not empty:
   - remove a node
   - look at its neighbours
   - if neighbor is unvisited: mark visited, add to Queue

---

## 13. DFS - Cycle Detection in Directed Graph

A cycle exists if, during DFS, you encounter a node that is already in the **current recursion path**.

Uses two boolean arrays:

- `visited[]` : node has been visited before
- `path[]` : node is currently in the DFS recursion path

`u` -> node you are standing on right now `v` -> a node that u points to (one neighbor of u), `u -> v`

**Rule**

| Case | Meaning |
| --- | --- |
| 1) `visited[v] == false` | go deeper: `dfs(v)` |
| 2) `visited[v] == true && path[v] == true` | **cycle!** |
| 3) `visited[v] == true && path[v] == false` | safe, skip |

```
function dfs(u):
    visited[u] = true
    path[u] = true
    for each neighbor v of u:
        if v is NOT visited:
            if dfs(v) return true
        else if path[v] is true:
            return true          // cycle found
    path[u] = false
    return false

function hasCycle(V):
    visited = array of size V, all false
    path    = array of size V, all false
    for i = 0 to V-1:
        if i is NOT visited:
            if dfs(i) return true
    return false
```

---

## 14. Topological Sorting - BFS (Kahn's Algo)

**Topological sorting** -> linear ordering of vertices in a directed acyclic graph (DAG) such that for edge u -> v, u appears before v.

```
0 --> 2 --> 3
1 --/

Valid:  0, 1, 2, 3     and     1, 0, 2, 3
```

**Kahn's Algo** -> uses BFS + indegree to perform topological sorting.

**Indegree** of a vertex = no. of incoming edges.

1. Calculate the indegree of every vertex
2. Add all vertices with degree 0 to a queue
3. While the queue is not empty:
   - Remove a vertex from the queue
   - Add it to topological ordering
   - Visit all its outgoing neighbors
   - Decrease each neighbor's indegree by 1
   - If a neighbor's indegree becomes 0, add it to queue
4. Return the ordering

**Cycle detection** -> if no. of processed vertices is less than V, there is a cycle.

---

## 15. Dijkstra's Algo - Shortest Path

Finds the shortest distance from a source node to all other nodes in a weighted graph.

**Use it when**

- graph has non-negative edge weights
- needs shortest path or minimum distance

**We use**

- Adjacency List -> store the graph
- Priority Queue (Min-heap) -> process the node with smallest distance first
- Distance Array -> stores the shortest distance found so far

**Algo steps**

1. Initialize all distances to Infinity in distance array
2. Set the source distance to 0 in distance array
3. Add `{0, source}` to priority queue (0 = distance)
4. While the queue is not empty:
   - Remove the node with smallest distance (top)
   - Visit its neighbors
   - Calculate `newDistance = currentDistance + edge weight`
   - If `newDistance < dist[neighbor]`, update distance and add the neighbor to queue
5. Return the distance array

---

## 16. Bellman-Ford Algo

Single source shortest path algo that calculates the shortest distance from one source node to every other reachable node.

It supports:

- Positive edge weights
- Zero edge weights
- Negative edge weights
- Detecting negative weight cycles

> **Note:** Bellman-Ford works on directed graphs. If a graph is undirected, convert to directed first.

**Step 1: Initialize distances**

- Set `dist[src] = 0`
- Set all other distances to INF

**Step 2: Handle graph edges**

- If graph is directed, use given edges
- If graph is undirected, convert each edge (u, v, w) into two directed edges: (u, v, w) and (v, u, w)

**Step 3: Relax all edges V-1 times**

```
for every edge (u, v, w):
    if (dist[u] != INF && dist[u] + w < dist[v]) {
        dist[v] = dist[u] + w;
    }
```

> **Extra (Step 4):** Do one more pass over all edges. If any distance still improves, the graph has a **negative weight cycle**.

---

## 17. DSU (Disjoint Set Union)

DSU is a data structure used to maintain groups of connected elements efficiently.

**Use cases:** connected components, cycle detection in undirected graphs, connectivity queries and Kruskal's algo.

### Core concept

DSU maintains two arrays:

- `parent[i]` -> parent of element i. If `parent[i] == i` then i is the root (representative) of its group
- `size[i]` -> no. of elements in group

There are two operations:

1. `find(x)` -> returns the root representing x's group
2. `union(a, b)` -> merges the groups containing a and b

### Optimizations

- **Path compression** -> During find(), make visited nodes point directly to the root. This makes future searches faster
- **Union by size** -> Attach the smaller group under the larger group to keep trees shallow. Update the size of the new root

### Template

```java
class DSU {
    int[] parent, size;

    DSU(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    int find(int x) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x]);   // path compression
    }

    boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) return false;     // already in same group

        if (size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }
        return true;
    }
}
```