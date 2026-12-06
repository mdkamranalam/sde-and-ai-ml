# Fast & Slow Pointers Pattern (Floyd's Tortoise & Hare)

A comprehensive revision and practice guide for the **Fast & Slow Pointers** algorithmic pattern — covering core intuition, mathematical proofs, visual diagrams, all practiced workspace problems, essential interview variations, edge cases, and complexity analysis.

---

## Table of Contents
1. [Core Intuition: How Fast & Slow Pointers Work](#1-core-intuition-how-fast--slow-pointers-work)
2. [When to Use Fast & Slow Pointers](#2-when-to-use-fast--slow-pointers)
3. [The 3 Core Variants & Templates](#3-the-3-core-variants--templates)
   - [Variant A: Finding the Middle](#variant-a-finding-the-middle)
   - [Variant B: Cycle Detection & Cycle Entrance (Floyd's Algorithm)](#variant-b-cycle-detection--cycle-entrance-floyds-algorithm)
   - [Variant C: Fixed-Gap Pointers (Nth from End)](#variant-c-fixed-gap-pointers-nth-from-end)
4. [Mathematical Proof: Why Phase 2 Finds the Cycle Entrance](#4-mathematical-proof-why-phase-2-finds-the-cycle-entrance)
5. [Walkthrough of Practiced Problems](#5-walkthrough-of-practiced-problems)
   - [1. Middle of the Linked List (LeetCode #876)](#1-middle-of-the-linked-list-leetcode-876)
   - [2. Linked List Cycle (LeetCode #141)](#2-linked-list-cycle-leetcode-141)
   - [3. Linked List Cycle II (LeetCode #142)](#3-linked-list-cycle-ii-leetcode-142)
   - [4. Happy Number (LeetCode #202)](#4-happy-number-leetcode-202)
   - [5. Find the Duplicate Number (LeetCode #287)](#5-find-the-duplicate-number-leetcode-287)
   - [6. Palindrome Linked List (LeetCode #234)](#6-palindrome-linked-list-leetcode-234)
   - [7. Maximum Twin Sum of a Linked List (LeetCode #2130)](#7-maximum-twin-sum-of-a-linked-list-leetcode-2130)
   - [8. Split a Circular Linked List into Two Halves](#8-split-a-circular-linked-list-into-two-halves)
   - [9. Circular Array Loop (LeetCode #457)](#9-circular-array-loop-leetcode-457)
6. [Bonus Must-Know Interview Problems](#6-bonus-must-know-interview-problems)
   - [LeetCode #19: Remove Nth Node From End of List](#leetcode-19-remove-nth-node-from-end-of-list)
   - [LeetCode #143: Reorder List](#leetcode-143-reorder-list)
7. [Common Pitfalls & Edge Cases](#7-common-pitfalls--edge-cases)
8. [Complexity Quick-Reference Cheat Sheet](#8-complexity-quick-reference-cheat-sheet)

---

## 1. Core Intuition: How Fast & Slow Pointers Work

The **Fast & Slow Pointers** pattern (also called **Floyd's Tortoise and Hare**) uses two pointers that move through a sequence (a linked list, an array interpreted as pointers, or a mathematical sequence) at **different speeds**.

Typically:
- `slow` moves **1 step** at a time (`slow = slow.next`).
- `fast` moves **2 steps** at a time (`fast = fast.next.next`).

### Why It's So Powerful
1. **Finding the Middle in 1 Pass:** When `fast` (moving at $2\times$ speed) reaches the end of the list, `slow` (moving at $1\times$ speed) is guaranteed to be at the **middle** — no need to count the length first!
2. **Detecting Cycles in $O(1)$ Space:** In a cyclic structure, `fast` approaches `slow` at a relative speed of $2 - 1 = 1$ step per iteration. Therefore, `fast` **cannot jump over** `slow`; they are mathematically guaranteed to collide inside the cycle, avoiding an $O(n)$ `HashSet`.

```text
Linear List (No Cycle):
1 -> 2 -> 3 -> 4 -> 5 -> null
          ^         ^
        slow       fast   (fast reaches end -> slow is at middle)

Cyclic List:
1 -> 2 -> 3 -> 4
          ^    |
          |    v
          6 <- 5   (fast catches slow inside the cycle because relative speed = 1)
```

---

## 2. When to Use Fast & Slow Pointers

Look for these signals in a problem:
- **Linked List Middle / Halves:** Finding the middle node, splitting a list, checking a palindrome, or pairing opposite ends (twin sum).
- **Cycle Detection / Loop Entrance:** Checking if a linked list, circular array, or repeated state transition loops forever.
- **Array as Implicit Linked List:** An array of size $n+1$ with values in $[1, n]$ where `index -> nums[index]` forms a graph with a guaranteed cycle (*Find the Duplicate Number*).
- **Constant Space Constraint ($O(1)$):** When a `HashSet` would solve it in $O(n)$ space, but the problem asks for $O(1)$ space.
- **$k$-th Element from the End:** Removing or finding the $n$-th node from the end in a single pass.

---

## 3. The 3 Core Variants & Templates

### Variant A: Finding the Middle

```java
// Returns the SECOND middle on even length (e.g., [1,2,3,4] -> 3)
ListNode slow = head;
ListNode fast = head;
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}
return slow;
```

> [!TIP]
> **First Middle vs. Second Middle (Crucial for Splitting!):**
> - Start `fast = head` with `while (fast != null && fast.next != null)` $\rightarrow$ `slow` lands on the **second middle** (index $\lfloor n/2 \rfloor$). Best for *Middle of the Linked List (LC #876)*.
> - Start `fast = head.next` with `while (fast != null && fast.next != null)` $\rightarrow$ `slow` lands on the **first middle** (index $\lfloor (n-1)/2 \rfloor$), which is the **tail of the first half**. Best for *splitting*, *Palindrome*, *Twin Sum*, and *Reorder List*.

---

### Variant B: Cycle Detection & Cycle Entrance (Floyd's Algorithm)

```java
ListNode slow = head, fast = head;

// Phase 1: Detect Cycle
while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow == fast) {
        // Phase 2: Find Cycle Entrance
        ListNode entry = head;
        while (entry != slow) {
            entry = entry.next;
            slow = slow.next;
        }
        return entry;
    }
}
return null; // No cycle
```

---

### Variant C: Fixed-Gap Pointers (Nth from End)

Move `fast` $n$ steps ahead first, then move both `slow` and `fast` at **1 step** each until `fast` reaches the end.

```java
ListNode dummy = new ListNode(0, head);
ListNode slow = dummy, fast = dummy;

for (int i = 0; i <= n; i++) {
    fast = fast.next;
}
while (fast != null) {
    slow = slow.next;
    fast = fast.next;
}
// slow.next is now the Nth node from the end
```

---

## 4. Mathematical Proof: Why Phase 2 Finds the Cycle Entrance

This is one of the most frequently asked follow-up questions in interviews (*"Why does resetting one pointer to `head` and moving both at speed 1 land on the cycle start?"*).

```mermaid
flowchart LR
    Head((head)) -->|L steps| Entry((Cycle Start))
    Entry -->|x steps| Meet((Meeting Point))
    Meet -->|C - x steps| Entry
```

Let:
- $L$ = distance from `head` to the **Cycle Start**
- $x$ = distance from **Cycle Start** to the **Meeting Point**
- $C$ = total length of the cycle

When `slow` and `fast` meet in Phase 1:
- Distance traveled by `slow`: $D_{\text{slow}} = L + x$
- Distance traveled by `fast`: $D_{\text{fast}} = L + x + k \cdot C$ *(where $k \ge 1$ is the number of extra full laps `fast` made)*

Since `fast` moves at twice the speed of `slow`:
$$2 \cdot D_{\text{slow}} = D_{\text{fast}}$$
$$2(L + x) = L + x + k \cdot C$$
$$L + x = k \cdot C$$
$$L = k \cdot C - x = (k - 1)C + (C - x)$$

**What this equation tells us:**
- Walking **$L$ steps** from `head` reaches the **Cycle Start**.
- Walking **$(C - x)$ steps** (plus $k - 1$ full laps) from the **Meeting Point** also reaches the **Cycle Start**!
- Therefore, moving `n1` (from `head`) and `n2` (from the meeting point) at **1 step each** guarantees they collide at the exact **Cycle Start**.

---

## 5. Walkthrough of Practiced Problems

### 1. Middle of the Linked List (LeetCode #876)

**File:** [`MiddleOfTheLinkedList.java`](./MiddleOfTheLinkedList.java)

#### Idea
Move `slow` by 1 and `fast` by 2. When `fast` reaches `null` (even length) or the last node (`fast.next == null`, odd length), `slow` is at the middle.

#### Visual Trace (`1 -> 2 -> 3 -> 4 -> 5 -> 6 -> null`)
```text
Step 0: [1] -> [2] -> [3] -> [4] -> [5] -> [6] -> null
        S,F

Step 1: [1] -> [2] -> [3] -> [4] -> [5] -> [6] -> null
                S      F

Step 2: [1] -> [2] -> [3] -> [4] -> [5] -> [6] -> null
                       S             F

Step 3: [1] -> [2] -> [3] -> [4] -> [5] -> [6] -> null
                              S                    F (null -> loop ends, return 4)
```

#### Code Snippet
```java
private static ListNode middleNode(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}
```
- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

---

### 2. Linked List Cycle (LeetCode #141)

**File:** [`LinkedListCycle.java`](./LinkedListCycle.java)

#### Idea
If there is no cycle, `fast` hits `null`. If there is a cycle, `fast` loops around and eventually catches `slow` (`slow == fast`).

#### Code Snippet
```java
private static boolean hasCycle(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;

        if (slow == fast) {
            return true;
        }
    }
    return false;
}
```
- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

---

### 3. Linked List Cycle II (LeetCode #142)

**File:** [`LinkedListCycle2.java`](./LinkedListCycle2.java)

#### Idea
1. Run Phase 1 until `slow == fast`.
2. Initialize `n1 = slow` and `n2 = head`.
3. Move both 1 step at a time until `n1 == n2`; return `n1`.

#### Code Snippet
```java
private static ListNode detectCycle(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;

        if (slow == fast) {
            ListNode n1 = slow;
            ListNode n2 = head;
            while (n1 != n2) {
                n1 = n1.next;
                n2 = n2.next;
            }
            return n1;
        }
    }
    return null;
}
```
- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

---

### 4. Happy Number (LeetCode #202)

**File:** [`HappyNumber.java`](./HappyNumber.java)

#### Idea
Repeatedly replacing a number by the sum of the squares of its digits forms an **implicit linked list**:
- Happy number (`19`): `19 -> 82 -> 68 -> 100 -> 1` (reaches `1`).
- Unhappy number (`2`): `2 -> 4 -> 16 -> 37 -> 58 -> 89 -> 145 -> 42 -> 20 -> 4` (loops forever!).

Use `slow` (1 transformation) and `fast` (2 transformations). If `fast == 1`, return `true`; if `slow == fast`, a cycle is detected so return `false`.

#### Code Snippet
```java
private static boolean isHappy(int n) {
    int slow = n;
    int fast = n;

    while (fast != 1) {
        slow = sumOfSquaresOfDigits(slow);
        fast = sumOfSquaresOfDigits(sumOfSquaresOfDigits(fast));

        if (fast == 1) return true;
        if (slow == fast) return false;
    }
    return true;
}

private static int sumOfSquaresOfDigits(int n) {
    int sum = 0;
    while (n > 0) {
        int digit = n % 10;
        sum += digit * digit;
        n /= 10;
    }
    return sum;
}
```
- **Time Complexity:** $O(\log n)$ — computing digit squares takes $O(\log_{10} n)$ and any number quickly drops into a bounded range ($\le 243$ for 3-digit+ numbers).
- **Space Complexity:** $O(1)$

---

### 5. Find the Duplicate Number (LeetCode #287)

**File:** [`FindTheDuplicateNumber.java`](./FindTheDuplicateNumber.java)

#### Idea
Given `nums` of length $n + 1$ with values in $[1, n]$, treat each index as a node and `nums[i]` as its `next` pointer (`i -> nums[i]`).
- Because values are in $[1, n]$, index `0` has no incoming edges (guaranteed outside any cycle).
- Because a duplicate value exists, two different indices point to the same node $\implies$ **the cycle entrance is the duplicate number**!

#### Visual Trace (`nums = [1, 3, 4, 2, 3]`)
```text
Index:  0 -> 1 -> 3 -> 2 -> 4 -> 3 (back to 3!)
                       ^         |
                       +---------+
Phase 1 (Meet):   slow = 0->1->3->2->4, fast = 0->3->4->2->3... meet inside cycle
Phase 2 (Entry):  n1 from 0, n2 from meeting point -> collide at 3 (the duplicate!)
```

#### Code Snippet
```java
private static int findDuplicate(int[] nums) {
    int slow = 0, fast = 0;
    do {
        slow = nums[slow];
        fast = nums[nums[fast]];
    } while (slow != fast);

    int n1 = 0;
    int n2 = slow;
    while (n1 != n2) {
        n1 = nums[n1];
        n2 = nums[n2];
    }
    return n1;
}
```
- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$ *(does not modify `nums`)*

---

### 6. Palindrome Linked List (LeetCode #234)

**File:** [`PalindromeLinkedList.java`](./PalindromeLinkedList.java)

#### Idea
1. Use Fast & Slow pointers to locate the middle of the list.
2. **Reverse** the second half of the list in-place.
3. Compare nodes from `head` (first half) and the reversed second half one by one.

> [!WARNING]
> **Watch Out for the Middle-Pointer Off-by-One Trap!**
> If you start `slow = head; fast = head;` with `while (fast != null && fast.next != null)`, on an even-length list like `1 -> 2 -> 3 -> 1`, `slow` lands on `3` (index 2). If you then reverse `slow.next` (`1`), you only compare `1` vs `1` and **skip comparing `2` vs `3`**, wrongly returning `true`!
> **Fix:** Either:
> - Reverse starting at `slow` itself (`curr = slow`, not `slow.next`), **OR**
> - Start `fast = head.next` so `slow` stops at the **tail of the first half** (index 1), then reverse `slow.next`.

#### Clean & Bug-Free Snippet
```java
private static boolean isPalindrome(Node head) {
    if (head == null || head.next == null) return true;

    // Stop slow at tail of first half
    Node slow = head, fast = head.next;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // Reverse second half (slow.next)
    Node prev = null, curr = slow.next;
    slow.next = null;
    while (curr != null) {
        Node temp = curr.next;
        curr.next = prev;
        prev = curr;
        curr = temp;
    }

    // Compare first half (head) and reversed second half (prev)
    while (prev != null) {
        if (prev.val != head.val) return false;
        prev = prev.next;
        head = head.next;
    }
    return true;
}
```
- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

---

### 7. Maximum Twin Sum of a Linked List (LeetCode #2130)

**File:** [`MaximumTwinSumOfALinkedList.java`](./MaximumTwinSumOfALinkedList.java)

#### Idea
In an even-length list of size $n$, the twin of node $i$ is node $n - 1 - i$.
1. Start `slow = head, fast = head.next` so `slow` stops at the **end of the first half**.
2. Reverse the second half (`slow.next`).
3. Walk `p1` from `head` and `p2` from `secondHalf`, updating `max = Math.max(max, p1.val + p2.val)`.

#### Visual Trace (`5 -> 4 -> 2 -> 1`)
```text
1. Split:     [5 -> 4]   and   [2 -> 1]
2. Reverse:   [5 -> 4]   and   [1 -> 2]
3. Twin Sums:  5 + 1 = 6,   4 + 2 = 6  --> Max = 6
```

#### Code Snippet
```java
private static int pairSum(Node head) {
    Node slow = head;
    Node fast = head.next;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    Node secondHalf = reverseList(slow.next);
    Node p1 = head, p2 = secondHalf;
    int max = Integer.MIN_VALUE;
    while (p2 != null) {
        max = Math.max(max, p1.val + p2.val);
        p1 = p1.next;
        p2 = p2.next;
    }
    return max;
}
```
- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

---

### 8. Split a Circular Linked List into Two Halves

**File:** [`SplitALinkedListIntoTwoHalves.java`](./SplitALinkedListIntoTwoHalves.java)

#### Idea
In a circular list, there is no `null` — the tail points back to `head`.
- Start `slow = head`, `fast = head.next`.
- Advance `slow` by 1 and `fast` by 2, checking `fast != head && fast.next != head` (and before the second `fast` step, check `if (fast.next != head) fast = fast.next;`).
- At the end: `slow` is the tail of the 1st half, `slow.next` is the head of the 2nd half, and `fast` is the tail of the 2nd half!
- Rewire: `fast.next = slow.next;` (closes 2nd half), then `slow.next = head;` (closes 1st half).

#### Visual Trace (`3 -> 2 -> 0 -> 4 -> 5 -> (back to 3)`)
```text
End of loop:  slow = 0,  fast = 5
1. fast.next = slow.next  -->  5.next = 4  (2nd half: 4 -> 5 -> 4)
2. slow.next = head       -->  0.next = 3  (1st half: 3 -> 2 -> 0 -> 3)
```

#### Code Snippet
```java
private static Pair<Node, Node> splitList(Node head) {
    if (head == null || head.next == head) {
        return new Pair<>(head, null);
    }

    Node slow = head;
    Node fast = head.next;
    while (fast != head && fast.next != head) {
        slow = slow.next;
        fast = fast.next;
        if (fast.next != head) {
            fast = fast.next;
        }
    }

    fast.next = slow.next;
    slow.next = head;
    return new Pair<>(head, fast.next);
}
```
- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$

---

### 9. Circular Array Loop (LeetCode #457)

**File:** [`CircularArrayLoop.java`](./CircularArrayLoop.java)

#### Idea
Each index `i` jumps to `(i + nums[i] % n + n) % n`. A valid cycle must satisfy two extra rules:
1. **Same Direction:** Every element in the cycle must be strictly positive (forward) or strictly negative (backward).
2. **Length > 1:** A self-loop (`nextIdx == curr`) is invalid.

To achieve $O(n)$ total time instead of $O(n^2)$, once a starting path fails to form a valid cycle, **mark every visited index along that path as `0`** so future iterations skip it immediately.

#### Code Snippet
```java
private static int getNext(int[] nums, int curr, boolean isForward) {
    if (nums[curr] == 0 || (nums[curr] > 0) != isForward) {
        return -1; // Direction changed or already marked dead
    }
    int nextIdx = next(nums, curr);
    if (nextIdx == curr) {
        return -1; // Cycle of length 1 is invalid
    }
    return nextIdx;
}

private static int next(int[] nums, int i) {
    int n = nums.length;
    return (i + nums[i] % n + n) % n; // Handles negative wrap-around safely
}
```
- **Time Complexity:** $O(n)$ — each index is visited at most a constant number of times before being zeroed out.
- **Space Complexity:** $O(1)$ *(in-place marking)*

---

## 6. Bonus Must-Know Interview Problems

### LeetCode #19: Remove Nth Node From End of List

**Variant:** Fixed-Gap Pointers (One Pass)
Use a `dummy` node before `head` to handle deleting the `head` itself cleanly.

```java
public ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode dummy = new ListNode(0, head);
    ListNode slow = dummy, fast = dummy;

    for (int i = 0; i <= n; i++) {
        fast = fast.next;
    }
    while (fast != null) {
        slow = slow.next;
        fast = fast.next;
    }
    slow.next = slow.next.next;
    return dummy.next;
}
```
- **Time:** $O(n)$ | **Space:** $O(1)$

---

### LeetCode #143: Reorder List

**Pattern Combo:** Find Middle + Reverse Second Half + Merge Alternatingly
Transforms `L0 -> L1 -> ... -> Ln-1 -> Ln` into `L0 -> Ln -> L1 -> Ln-1 -> ...`

```java
public void reorderList(ListNode head) {
    if (head == null || head.next == null) return;

    // 1. Find middle (end of first half)
    ListNode slow = head, fast = head.next;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // 2. Reverse second half
    ListNode second = reverse(slow.next);
    slow.next = null;

    // 3. Merge two halves alternatingly
    ListNode first = head;
    while (second != null) {
        ListNode tmp1 = first.next, tmp2 = second.next;
        first.next = second;
        second.next = tmp1;
        first = tmp1;
        second = tmp2;
    }
}
```
- **Time:** $O(n)$ | **Space:** $O(1)$

---

## 7. Common Pitfalls & Edge Cases

| Pitfall | Why It Happens | How to Prevent It |
|---|---|---|
| **`NullPointerException` on `fast.next.next`** | Checking only `fast != null` in the `while` loop. | Always check **`while (fast != null && fast.next != null)`**. |
| **Wrong middle on even-length lists** | Mixing up `fast = head` vs `fast = head.next`. | Use `fast = head` for the 2nd middle; use `fast = head.next` when splitting a list into two halves. |
| **Forgetting to cut the list (`slow.next = null`)** | Leaving the 1st half connected to the reversed 2nd half creates a cycle or infinite loop. | Always set `slow.next = null` before or right after reversing `slow.next`. |
| **Negative Modulo in Java (`%`)** | In Java, `-3 % 5 == -3` (negative!). | Always use **`((i + nums[i]) % n + n) % n`** or `(i + nums[i] % n + n) % n`. |
| **Single-node or empty list (`head == null`)** | Calling `head.next` before null-checking. | Add `if (head == null || head.next == null)` guards at the top. |

---

## 8. Complexity Quick-Reference Cheat Sheet

| Problem | LeetCode # | Variant Used | Time Complexity | Space Complexity |
|---|---|---|---|---|
| **Middle of the Linked List** | #876 | Find Middle (`fast = head`) | $O(n)$ | $O(1)$ |
| **Linked List Cycle** | #141 | Floyd's Phase 1 | $O(n)$ | $O(1)$ |
| **Linked List Cycle II** | #142 | Floyd's Phase 1 + Phase 2 | $O(n)$ | $O(1)$ |
| **Happy Number** | #202 | Implicit Cycle Detection | $O(\log n)$ | $O(1)$ |
| **Find the Duplicate Number** | #287 | Array-as-Graph + Floyd's | $O(n)$ | $O(1)$ |
| **Palindrome Linked List** | #234 | Middle + Reverse + Compare | $O(n)$ | $O(1)$ |
| **Maximum Twin Sum** | #2130 | First Middle + Reverse + Compare | $O(n)$ | $O(1)$ |
| **Split Circular Linked List** | GFG | Circular Middle (`fast != head`) | $O(n)$ | $O(1)$ |
| **Circular Array Loop** | #457 | Same-Direction Cycle + Zero Marking | $O(n)$ | $O(1)$ |
| **Remove Nth From End** | #19 | Fixed-Gap Pointers + Dummy Node | $O(n)$ | $O(1)$ |
| **Reorder List** | #143 | Middle + Reverse + Merge | $O(n)$ | $O(1)$ |
