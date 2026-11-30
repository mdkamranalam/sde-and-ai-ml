# Two Pointers Pattern

A comprehensive revision and practice guide for the **Two Pointers** algorithmic pattern — covering core intuition, sub-pattern templates, visual diagrams, solved workspace problems, classic LeetCode problems, edge cases, and complexity analysis.

---

## Table of Contents
1. [Core Intuition: Why Two Pointers?](#1-core-intuition-why-two-pointers)
2. [When to Use Two Pointers (Pattern Recognition)](#2-when-to-use-two-pointers-pattern-recognition)
3. [The 4 Sub-Patterns & Templates](#3-the-4-sub-patterns--templates)
   - [Sub-Pattern A: Opposite Direction (Converging)](#sub-pattern-a-opposite-direction-converging)
   - [Sub-Pattern B: Parallel Pointers (Two Sequences)](#sub-pattern-b-parallel-pointers-two-sequences)
   - [Sub-Pattern C: Same Direction (Read / Write or Fast / Slow)](#sub-pattern-c-same-direction-read--write-or-fast--slow)
   - [Sub-Pattern D: Path Equalization (Intersection Trick)](#sub-pattern-d-path-equalization-intersection-trick)
4. [Walkthrough of Practiced Problems](#4-walkthrough-of-practiced-problems)
   - [1. Valid Palindrome (String & Array)](#1-valid-palindrome-string--array)
   - [2. Reverse String (LeetCode #344)](#2-reverse-string-leetcode-344)
   - [3. Strobogrammatic Number (LeetCode #246)](#3-strobogrammatic-number-leetcode-246)
   - [4. Merge Two Sorted Arrays](#4-merge-two-sorted-arrays)
   - [5. Valid Word Abbreviation (LeetCode #408)](#5-valid-word-abbreviation-leetcode-408)
   - [6. Lowest Common Ancestor of a Binary Tree III (LeetCode #1650)](#6-lowest-common-ancestor-of-a-binary-tree-iii-leetcode-1650)
5. [Essential Classic LeetCode Problems (Must-Know)](#5-essential-classic-leetcode-problems-must-know)
   - [LeetCode #167: Two Sum II — Input Array Is Sorted](#leetcode-167-two-sum-ii--input-array-is-sorted)
   - [LeetCode #15: 3Sum](#leetcode-15-3sum)
   - [LeetCode #11: Container With Most Water](#leetcode-11-container-with-most-water)
   - [LeetCode #26: Remove Duplicates from Sorted Array](#leetcode-26-remove-duplicates-from-sorted-array)
6. [Common Pitfalls & Edge Cases](#6-common-pitfalls--edge-cases)
7. [Complexity Quick-Reference Cheat Sheet](#7-complexity-quick-reference-cheat-sheet)

---

## 1. Core Intuition: Why Two Pointers?

A brute-force approach on pairs or sequences typically checks every possible combination using **nested loops**, resulting in $O(n^2)$ time complexity.

The **Two Pointers** pattern eliminates redundant comparisons by maintaining **two indices (or object references)** that move through the data structure in a coordinated, monotonic way. Because each pointer typically traverses the input **at most once**, time complexity drops from $O(n^2)$ to **$O(n)$**, usually with **$O(1)$ extra space**.

```text
Brute Force (Nested Loops):     Two Pointers (Single Pass):
for i in 0..n:                  left = 0, right = n - 1
  for j in i+1..n:              while (left < right):
    check(i, j)  --> O(n^2)       decide which pointer moves  --> O(n)
```

---

## 2. When to Use Two Pointers (Pattern Recognition)

Look for these signals in a problem statement:
1. **Sorted Input (or Sortable):** Finding pairs/triplets with a target sum, merging sorted sequences, or removing duplicates.
2. **Symmetry / Reversal:** Checking palindromes, reversing arrays/strings in-place, or rotating/mirroring characters.
3. **Two Separate Sequences:** Matching, comparing, or merging two strings or arrays (`i` in input A, `j` in input B).
4. **In-Place Array Modification:** Partitioning, moving zeroes, or deduplicating without allocating a new array (`O(1)` space).
5. **Linked Structures / Parent Pointers:** Finding intersections, cycles, or the $k$-th node from the end.

---

## 3. The 4 Sub-Patterns & Templates

### Sub-Pattern A: Opposite Direction (Converging)

Two pointers start at opposite ends (`left = 0`, `right = n - 1`) and move toward each other until they meet.

```text
Index:    0     1     2     3     4
Array:  [ 10 ,  20 ,  30 ,  40 ,  50 ]
          ^                       ^
        left --->           <--- right
```

**Template:**
```java
int left = 0;
int right = arr.length - 1;

while (left < right) { // Use (left <= right) if the middle element must also be checked!
    if (/* condition met */) {
        left++;
        right--;
    } else if (/* need larger value */) {
        left++;
    } else {
        right--;
    }
}
```

> [!TIP]
> **`left < right` vs `left <= right`:**
> - Use `left < right` when comparing **pairs** or **swapping** (a single middle element doesn't need to be swapped with itself).
> - Use `left <= right` when a **single middle element** can independently fail a condition (e.g., *Strobogrammatic Number*, where `'2'` in the center is invalid!).

---

### Sub-Pattern B: Parallel Pointers (Two Sequences)

One pointer tracks position in Sequence A (`i`), and another tracks position in Sequence B (`j`). Both move forward independently based on comparison rules.

```text
Seq A:  [ 1 ,  3 ,  5 ]        Seq B:  [ 2 ,  4 ,  6 ]
          ^                              ^
          i --->                         j --->
```

**Template:**
```java
int i = 0, j = 0;

while (i < a.length && j < b.length) {
    if (/* a[i] relates to b[j] */) {
        i++;
    } else {
        j++;
    }
}

// Handle any remaining elements in A or B if needed
```

---

### Sub-Pattern C: Same Direction (Read / Write or Fast / Slow)

Both pointers start at the beginning (`slow = 0, fast = 0`). `fast` explores ahead, while `slow` tracks the boundary of the processed/valid region.

```text
Index:    0     1     2     3     4
Array:  [ 1 ,   1 ,   2 ,   2 ,   3 ]
          ^           ^
         slow        fast (explores ahead)
```

**Template:**
```java
int slow = 0;
for (int fast = 0; fast < nums.length; fast++) {
    if (/* nums[fast] is valid / should be kept */) {
        nums[slow] = nums[fast];
        slow++;
    }
}
```

---

### Sub-Pattern D: Path Equalization (Intersection Trick)

Two pointers traverse different-length paths. When a pointer reaches the end (`null`), it restarts at the **other** starting point. Both end up traveling the exact same total distance ($L_1 + L_2$) and meet at the intersection node.

```mermaid
flowchart LR
    P1["Path P: a + c"] --> Null1["null -> jump to Q"] --> Q1["Path Q: b + c"]
    P2["Path Q: b + c"] --> Null2["null -> jump to P"] --> Q2["Path P: a + c"]
```

---

## 4. Walkthrough of Practiced Problems

### 1. Valid Palindrome (String & Array)

**Files:** [`validPalindromeInString.java`](file:///Users/md.kamranalam/Programming/sde_and_ai_ml/software_engineering/dsa/dsa_patterns/1_two_pointers/validPalindromeInString.java) | [`validPalindromeInArrays.java`](file:///Users/md.kamranalam/Programming/sde_and_ai_ml/software_engineering/dsa/dsa_patterns/1_two_pointers/validPalindromeInArrays.java)

#### Idea
A palindrome reads the same forwards and backwards. Place `left` at `0` and `right` at `n - 1`. At each step, compare `left` and `right`. If they differ, immediately return `false`. Otherwise, move both inward.

#### Visual Trace (`"level"`)
```text
Step 1:  l  e  v  e  l      'l' == 'l' -> left++, right--
         ^           ^
         L           R

Step 2:  l  e  v  e  l      'e' == 'e' -> left++, right--
            ^     ^
            L     R

Step 3:  l  e  v  e  l      L == R (loop ends) -> return true
               ^
              L,R
```

#### Code Snippet
```java
private static boolean checkPalindrome(String str) {
    int left = 0;
    int right = str.length() - 1;
    while (left < right) {
        if (str.charAt(left) != str.charAt(right)) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}
```

- **Time Complexity:** $O(n)$ — at most $n / 2$ comparisons.
- **Space Complexity:** $O(1)$ — only two integer pointers.

> [!NOTE]
> **LeetCode #125 (Valid Palindrome):** Same pattern, except you skip non-alphanumeric characters using `while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;` (and similarly for `right`), then compare `Character.toLowerCase(...)`.

---

### 2. Reverse String (LeetCode #344)

**File:** [`reverseString.java`](file:///Users/md.kamranalam/Programming/sde_and_ai_ml/software_engineering/dsa/dsa_patterns/1_two_pointers/reverseString.java)

#### Idea
Swap characters at `left` and `right` in-place while converging toward the center.

#### Visual Trace (`{'h', 'e', 'l', 'l', 'o'}`)
```text
Initial:  [ h , e , l , l , o ]
            L               R
Swap 1:   [ o , e , l , l , h ]   (L=1, R=3)
                L       R
Swap 2:   [ o , l , l , e , h ]   (L=2, R=2 -> L < R is false, stop)
                    L,R
```

#### Code Snippet
```java
private static void reverseStr(char[] s) {
    int left = 0;
    int right = s.length - 1;
    while (left < right) {
        char temp = s[left];
        s[left] = s[right];
        s[right] = temp;
        left++;
        right--;
    }
}
```

> [!WARNING]
> **Subtle Bug Alert in Single-Index `for` Loop:**
> If you write `int n = s.length - 1; for (int i = 0; i < n / 2; i++)`, it fails for **even-length arrays**!
> Example: `{'a', 'b', 'c', 'd'}` has `s.length = 4`, so `n = 3` and `n / 2 = 1`. The loop only runs for `i = 0`, swapping `'a'` and `'d'`, and **skips** swapping `'b'` and `'c'`! Using two pointers (`while (left < right)`) completely avoids this off-by-one bug.

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$ (in-place)

---

### 3. Strobogrammatic Number (LeetCode #246)

**File:** [`strobogrammatic_number.java`](file:///Users/md.kamranalam/Programming/sde_and_ai_ml/software_engineering/dsa/dsa_patterns/1_two_pointers/strobogrammatic_number.java)

#### Idea
A number is strobogrammatic if it looks identical when rotated **180 degrees**.
Only 5 digits are valid under 180° rotation:
- `'0' <-> '0'`
- `'1' <-> '1'`
- `'8' <-> '8'`
- `'6' <-> '9'`
- `'9' <-> '6'`
Digits `2, 3, 4, 5, 7` are **never** valid.

#### Visual Trace (`"198861"`)
```text
i=0, j=5:  '1' maps to '1' == s[5] ('1') ✓
i=1, j=4:  '9' maps to '6' == s[4] ('6') ✓
i=2, j=3:  '8' maps to '8' == s[3] ('8') ✓
i=3, j=2:  i > j -> stop, return true!
```

#### Code Snippet
```java
private static boolean isStrobogrammaticNumber(Map<Character, Character> map, String s) {
    int i = 0;
    int j = s.length() - 1;

    while (i <= j) { // <= is REQUIRED so middle digit on odd length is validated
        char l = s.charAt(i);
        char r = s.charAt(j);

        if (!map.containsKey(l) || map.get(l) != r) {
            return false;
        }
        i++;
        j--;
    }
    return true;
}
```

- **Time Complexity:** $O(n)$
- **Space Complexity:** $O(1)$ — the `HashMap` always holds a constant 5 entries.

---

### 4. Merge Two Sorted Arrays

**File:** [`mergeTwoArrays.java`](file:///Users/md.kamranalam/Programming/sde_and_ai_ml/software_engineering/dsa/dsa_patterns/1_two_pointers/mergeTwoArrays.java)

#### Idea
Use parallel pointers `left` (on `arr1`) and `right` (on `arr2`), plus a write pointer `k` on `combine`. Always pick the smaller element and advance its pointer. Once one array finishes, copy the remaining elements from the other array.

#### Visual Trace
```text
arr1: [ 1, 2, 3 ]        arr2: [ 2, 6, 7 ]
        ^                        ^
       left                    right

1 <= 2  --> write 1, left++
2 <= 2  --> write 2, left++
3 >  2  --> write 2, right++
3 <= 6  --> write 3, left++  (arr1 exhausted -> copy remaining [6, 7] from arr2)
Result: [ 1, 2, 2, 3, 6, 7 ]
```

#### Code Snippet
```java
private static int[] merge(int[] arr1, int[] arr2) {
    int[] combine = new int[arr1.length + arr2.length];
    int left = 0, right = 0, k = 0;

    while (left < arr1.length && right < arr2.length) {
        if (arr1[left] <= arr2[right]) {
            combine[k++] = arr1[left++];
        } else {
            combine[k++] = arr2[right++];
        }
    }

    while (left < arr1.length) combine[k++] = arr1[left++];
    while (right < arr2.length) combine[k++] = arr2[right++];

    return combine;
}
```

- **Time Complexity:**
  - `merge()` alone (on pre-sorted arrays): **$O(m + n)$**
  - Including `Arrays.sort(arr1)` and `Arrays.sort(arr2)`: **$O(m \log m + n \log n)$**
- **Space Complexity:** **$O(m + n)$** to allocate the `combine` array (or $O(1)$ auxiliary space if excluding the output array).

> [!TIP]
> **LeetCode #88 (Merge Sorted Array — In-Place):**
> When `nums1` has trailing zeroes of size $m + n$, merge **from the back** (`p1 = m - 1`, `p2 = n - 1`, `write = m + n - 1`) picking the **largest** element first. That achieves **$O(1)$ space** without overwriting unread elements in `nums1`!

---

### 5. Valid Word Abbreviation (LeetCode #408)

**File:** [`validWordAbbreviation.java`](file:///Users/md.kamranalam/Programming/sde_and_ai_ml/software_engineering/dsa/dsa_patterns/1_two_pointers/validWordAbbreviation.java)

#### Idea
Track `i` in `word` and `j` in `abbr`:
- If `abbr[j]` is a letter, it must match `word[i]`; advance both `i++`, `j++`.
- If `abbr[j]` is a digit:
  - **Edge Case:** If it is `'0'`, return `false` (leading zeros like `"01"` or `"0"` are invalid).
  - Parse the full multi-digit number `curr` by advancing `j`, then jump `i += curr`.
- At the end, **both** strings must be completely consumed: `i == word.length() && j == abbr.length()`.

#### Visual Trace (`word = "internationalization"`, `abbr = "i18n"`)
```text
word: i  n t e r n a t i o n a l i z a t i o  n
      ^                                       ^
     i=0                                    i=19 (after i += 18)

abbr: i  1 8  n
      ^  ^    ^
     j=0 j=1  j=3 (after parsing 18)

Step 1: 'i' == 'i' -> i=1, j=1
Step 2: parse '1','8' -> curr=18, j=3, i = 1 + 18 = 19
Step 3: word[19] ('n') == abbr[3] ('n') -> i=20, j=4
End:    i == 20 == word.length() && j == 4 == abbr.length() -> true!
```

#### Code Snippet
```java
private static boolean isValid(String word, String abbr) {
    int i = 0, j = 0;
    while (i < word.length() && j < abbr.length()) {
        char abbrChar = abbr.charAt(j);
        if (Character.isDigit(abbrChar)) {
            if (abbrChar == '0') return false; // No leading zeros

            int curr = 0;
            while (j < abbr.length() && Character.isDigit(abbr.charAt(j))) {
                curr = curr * 10 + (abbr.charAt(j) - '0');
                j++;
            }
            i += curr;
        } else {
            if (word.charAt(i) != abbrChar) return false;
            i++;
            j++;
        }
    }
    return i == word.length() && j == abbr.length();
}
```

- **Time Complexity:** $O(|word| + |abbr|)$ (bounded by $O(|abbr|)$ inside the loop since `j` advances every iteration).
- **Space Complexity:** $O(1)$

---

### 6. Lowest Common Ancestor of a Binary Tree III (LeetCode #1650)

**File:** [`LowestCommonAncestorOfABinaryTree3.java`](file:///Users/md.kamranalam/Programming/sde_and_ai_ml/software_engineering/dsa/dsa_patterns/1_two_pointers/LowestCommonAncestorOfABinaryTree3.java)

#### Idea
Each node has a `parent` pointer, making the upward paths from `p` and `q` to the root equivalent to **two intersecting linked lists** (just like *LeetCode #160: Intersection of Two Linked Lists*).
If `p` is at depth $d_p$ and `q` is at depth $d_q$, they may be at different distances from the LCA. By redirecting pointer `a` to `q` when `a == null` and pointer `b` to `p` when `b == null`, **both pointers travel the exact same total distance** before meeting at the LCA.

#### Tree & Pointer Trace
```mermaid
flowchart TD
    7((7)) --> 5((5))
    7 --> 6((6))
    5 --> 3((3))
    6 --> 4((4))
    3 --> 2((2))
    3 --> 1((1))
```

Suppose `p = 1` (depth 3) and `q = 4` (depth 2):
- **Path `a` (starts at `1`):** `1 -> 3 -> 5 -> 7 -> null -> 4 -> 6 -> 7`
- **Path `b` (starts at `4`):** `4 -> 6 -> 7 -> null -> 1 -> 3 -> 5 -> 7`
- Both pointers land on **`7`** at step 8!

#### Code Snippet
```java
private static Node lowestCommonAncestor(Node p, Node q) {
    if (p == null || q == null) return null;

    Node a = p;
    Node b = q;

    while (a != b) {
        a = (a == null) ? q : a.parent;
        b = (b == null) ? p : b.parent;
    }
    return a;
}
```

- **Time Complexity:** $O(h)$, where $h$ is the height of the tree ($O(n)$ worst-case for a skewed tree).
- **Space Complexity:** $O(1)$ — avoids storing ancestors in a `HashSet`.

---

## 5. Essential Classic LeetCode Problems (Must-Know)

These 4 problems are the highest-yield interview questions for mastering Two Pointers:

### LeetCode #167: Two Sum II — Input Array Is Sorted

**Pattern:** Opposite Direction (Converging)
Because the array is sorted, if `sum < target`, we **must** increase the sum (`left++`); if `sum > target`, we **must** decrease the sum (`right--`).

```java
public int[] twoSum(int[] numbers, int target) {
    int left = 0, right = numbers.length - 1;
    while (left < right) {
        int sum = numbers[left] + numbers[right];
        if (sum == target) {
            return new int[]{left + 1, right + 1}; // 1-indexed result
        } else if (sum < target) {
            left++;
        } else {
            right--;
        }
    }
    return new int[]{-1, -1};
}
```
- **Time:** $O(n)$ | **Space:** $O(1)$

---

### LeetCode #15: 3Sum

**Pattern:** Sorting + Fix 1 Element + Opposite Direction Two Pointers
Sort the array, fix `nums[i]`, and solve Two Sum for `-nums[i]` on `[i + 1, n - 1]`. **Skip duplicates** at `i`, `left`, and `right` to guarantee unique triplets.

```java
public List<List<Integer>> threeSum(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> res = new ArrayList<>();

    for (int i = 0; i < nums.length - 2; i++) {
        if (i > 0 && nums[i] == nums[i - 1]) continue; // Skip duplicate i
        if (nums[i] > 0) break; // Optimization: sorted positives cannot sum to 0

        int left = i + 1, right = nums.length - 1;
        while (left < right) {
            int sum = nums[i] + nums[left] + nums[right];
            if (sum == 0) {
                res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                while (left < right && nums[left] == nums[left + 1]) left++;   // Skip dup
                while (left < right && nums[right] == nums[right - 1]) right--; // Skip dup
                left++;
                right--;
            } else if (sum < 0) {
                left++;
            } else {
                right--;
            }
        }
    }
    return res;
}
```
- **Time:** $O(n^2)$ | **Space:** $O(\log n)$ to $O(n)$ (sorting stack/auxiliary, excluding output)

---

### LeetCode #11: Container With Most Water

**Pattern:** Opposite Direction (Greedy Shrinking)
Area = `min(height[left], height[right]) * (right - left)`.
Since width `(right - left)` always shrinks, the only way to possibly find a **larger** area is to move the **shorter** wall inward, hoping to find a taller wall.

```java
public int maxArea(int[] height) {
    int left = 0, right = height.length - 1;
    int maxArea = 0;

    while (left < right) {
        int h = Math.min(height[left], height[right]);
        int w = right - left;
        maxArea = Math.max(maxArea, h * w);

        if (height[left] < height[right]) {
            left++;
        } else {
            right--;
        }
    }
    return maxArea;
}
```
- **Time:** $O(n)$ | **Space:** $O(1)$

---

### LeetCode #26: Remove Duplicates from Sorted Array

**Pattern:** Same Direction (Read / Write)
`slow` points to the last confirmed unique element; `fast` scans ahead for the next distinct value.

```java
public int removeDuplicates(int[] nums) {
    if (nums.length == 0) return 0;
    int slow = 0;
    for (int fast = 1; fast < nums.length; fast++) {
        if (nums[fast] != nums[slow]) {
            slow++;
            nums[slow] = nums[fast];
        }
    }
    return slow + 1; // Count of unique elements
}
```
- **Time:** $O(n)$ | **Space:** $O(1)$

---

## 6. Common Pitfalls & Edge Cases

| Pitfall | Why It Happens | How to Prevent It |
|---|---|---|
| **Loop condition `left < right` vs `left <= right`** | Forgetting whether the middle element needs validation. | Use `left < right` for swaps/pairs; use `left <= right` when a single middle element can invalidate the result (e.g., Strobogrammatic). |
| **Incomplete consumption of two sequences** | Returning `true` as soon as one pointer finishes. | Always verify `i == a.length() && j == b.length()` (e.g., Valid Word Abbreviation) or drain remaining elements (e.g., Merge Arrays). |
| **Leading Zeros in Abbreviations** | Treating `'0'` as a valid skip count. | Explicitly check `if (abbrChar == '0') return false;` before parsing digits. |
| **Forgetting to Skip Duplicates** | Returning duplicate triplets in *3Sum*. | Advance pointers past equal adjacent elements: `while (left < right && nums[left] == nums[left + 1]) left++;`. |
| **Modifying Unsorted Input** | Applying converging sum pointers without sorting first. | Always verify if the input is sorted; if not, sort it ($O(n \log n)$) or use a `HashMap` instead. |
| **Empty / Single-Element Inputs** | Array length 0 or 1 causing out-of-bounds access. | Guard with `if (arr == null || arr.length <= 1)` or ensure `right = length - 1` naturally skips `while (left < right)`. |

---

## 7. Complexity Quick-Reference Cheat Sheet

| Problem | Sub-Pattern | Time Complexity | Space Complexity |
|---|---|---|---|
| **Valid Palindrome** (String / Array) | Opposite Direction | $O(n)$ | $O(1)$ |
| **Reverse String** (LC #344) | Opposite Direction | $O(n)$ | $O(1)$ |
| **Strobogrammatic Number** (LC #246) | Opposite Direction | $O(n)$ | $O(1)$ |
| **Two Sum II** (LC #167) | Opposite Direction | $O(n)$ | $O(1)$ |
| **Container With Most Water** (LC #11) | Opposite Direction | $O(n)$ | $O(1)$ |
| **3Sum** (LC #15) | Sort + Opposite Direction | $O(n^2)$ | $O(\log n) - O(n)$ |
| **Merge Two Sorted Arrays** | Parallel Pointers | $O(m + n)$ *(pre-sorted)* | $O(m + n)$ *(new array)* / $O(1)$ *(LC #88 in-place)* |
| **Valid Word Abbreviation** (LC #408) | Parallel Pointers | $O(\|word\| + \|abbr\|)$ | $O(1)$ |
| **Remove Duplicates** (LC #26) | Same Direction (Read/Write) | $O(n)$ | $O(1)$ |
| **LCA of Binary Tree III** (LC #1650) | Path Equalization | $O(h)$ *(worst $O(n)$)* | $O(1)$ |
