# Sorting and Bit Manipulation

All sorting algorithms with a comparison table, and bitwise operators with classic tricks.


# Part 1: Sorting

Terms used below:

- **Stable:** equal elements keep their original relative order
- **In-place:** sorts using no extra array
- **TC:** time complexity, **SC:** space complexity

## 1. Selection Sort

Go through the array, find the smallest number, put it at front. Then find the next smallest, put it at 2nd. Keep going.

```
[64, 25, 12, 22]  -> smallest 12 to front  -> [12, 25, 64, 22]
                  -> next smallest 22      -> [12, 22, 64, 25]
                  -> next smallest 25      -> [12, 22, 25, 64]
```

- Not stable (does not guarantee relative order)
- In-place
- TC: O(n^2)
- SC: O(1)

---

## 2. Insertion Sort

Pick the next number, compare it backward with numbers before it, keep shifting bigger ones right until you find its correct spot, then drop it.

- Stable
- In-place
- TC: Best O(n), Avg/Worst O(n^2)
- SC: O(1)

---

## 3. Bubble Sort

Compare every pair of neighbours, if the left one is bigger than the right, SWAP them. Do full passes until no swaps needed.

- Stable
- In-place
- TC: Best O(n), Avg/Worst O(n^2)
- SC: O(1)

---

## 4. Merge Sort

Split the array into halves again and again until single elements. Then merge them back together in sorted order (compare only the first element of each half).

```
          [38, 27, 43, 3]
           /            \
      [38, 27]        [43, 3]
       /    \          /    \
    [38]   [27]     [43]   [3]
       \    /          \    /
      [27, 38]        [3, 43]
           \            /
          [3, 27, 38, 43]
```

- Stable
- Non in-place
- TC: O(n log n)
- SC: O(n)

---

## 5. Recursive Bubble Sort

Same as bubble sort (compare neighbour and swap if wrong order) but instead of using a loop for passes, use recursion.

- Stable
- In-place
- TC: Best O(n), Avg/Worst O(n^2)
- SC: O(n)

---

## 6. Recursive Insertion Sort

Same as insertion sort. First sort everything except the last element (recursive call), then insert the last element into its correct position.

- Stable
- In-place
- TC: Best O(n), Worst O(n^2)
- SC: O(n)

---

## 7. Quick Sort

Pick a pivot element. Put all smaller elements to its left, bigger elements to its right. Now the pivot is in its correct position. Recursively do the same for the left part and right part.

- Not stable
- In-place
- Best/Avg: O(n log n), Worst: O(n^2)
- Space: O(log n)

### Sorting Cheat Sheet

> **Extra:** all seven side by side, built from your notes.

| Sort | Stable | In-place | Time (Best) | Time (Avg/Worst) | Space |
| --- | --- | --- | --- | --- | --- |
| Selection | No | Yes | O(n^2) | O(n^2) | O(1) |
| Insertion | Yes | Yes | O(n) | O(n^2) | O(1) |
| Bubble | Yes | Yes | O(n) | O(n^2) | O(1) |
| Merge | Yes | No | O(n log n) | O(n log n) | O(n) |
| Recursive Bubble | Yes | Yes | O(n) | O(n^2) | O(n) |
| Recursive Insertion | Yes | Yes | O(n) | O(n^2) | O(n) |
| Quick | No | Yes | O(n log n) | Avg O(n log n), Worst O(n^2) | O(log n) |

---

# Part 2: Bit Manipulation

All numbers are stored as bits (0s and 1s). Bitwise operators work on those bits directly.

## 8. AND ( & )

Behaves like multiply. Gives 1 only when both bits are 1, else 0.

**Used for checking a bit is on**

```
13 -> 1101              9 -> 1001
 4 -> 0100              4 -> 0100
     ----                   ----
     0100 = 4               0000 = 0
(non-zero, bit 2 is on)  (zero, bit 2 is not on)
```

**Odd / even check**

AND with 1 keeps only the last bit. If the last bit is 1, the number is odd, else even.

```java
if ((n & 1) == 1) { /* odd */ } else { /* even */ }
```

---

## 9. OR ( | )

Gives 1 if either one or both is 1. Only gives 0 when both are 0.

**Turning a bit ON**

```
8 -> 1000
1 -> 0001
     ----
     1001 -> 9  (bit 0 switched ON)
```

---

## 10. XOR ( ^ )

Checks if those two bits are different.

```
12 -> 1100
10 -> 1010
      ----
      0110 = 6
```

**Properties**

1. A number XOR itself is 0: `5 ^ 5 -> 0101 ^ 0101 -> 0`
2. A number XOR 0 stays itself: `5 ^ 0 -> 0101 ^ 0000 -> 0101 -> 5`
3. Order does not matter

---

## 11. NOT ( \~ )

Flips every single bit.

```
 5 -> ... 0000 0101
~5 -> ... 1111 1010
```

> **Extra:** In Java, `~n` equals `-(n + 1)`, so `~5` is `-6`.

---

## 12. Shifts

### Left shift ( << )

Each shift **doubles** the number.

```
3      -> 0000 0011 -> 3
3 << 1 -> 0000 0110 -> 6
3 << 2 -> 0000 1100 -> 12
```

`1 << i` creates a number with exactly one bit on at position i.

```
1 << 0 -> 0001
1 << 1 -> 0010
1 << 3 -> 1000
```

### Right shift ( >> )

Pushes bits to the right, dropping whatever falls off the end. Each shift by one **halves** the number.

```
12       -> 0000 1100 -> 12
12 >> 1  -> 0000 0110 -> 6
12 >> 2  -> 0000 0011 -> 3
```

---

## 13. Classic Tricks

### n & (n-1)

Removes the lowest set bit.

```
12 -> 1100   (lowest set bit is removed)
11 -> 1011
      ----
      1000
```

**Use cases**

1. Counting set bits
2. Power of two check

```
8 & 7 -> 1000 & 0111 -> 0000 -> power of two
6 & 5 -> 0110 & 0101 -> 0100 -> not power of two
```

### n & (-n)

Isolates the lowest set bit.

```
 12 -> 0000 1100
-12 -> 1111 0100
       ---------
       0000 0100 -> 4
```