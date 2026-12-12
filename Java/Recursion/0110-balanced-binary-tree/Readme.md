# 🌳 110. Balanced Binary Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen)
![Topic](https://img.shields.io/badge/Topic-Java-orange)
![Status](https://img.shields.io/badge/Status-Accepted-success)

**Concepts:** Binary Tree · Recursion · Height · DFS

---

## ✅ Problem Summary

- ✅ Given the root of a binary tree, return `true` if it is height-balanced
- ✅ Balanced means that at **every** node, the left and right heights differ by at most 1
- ✅ An empty tree is balanced

---

## 🧩 Solution

```java
class Solution {
    public boolean isBalanced(TreeNode root) {

        if (root == null) {
            return true;
        }

        int diff = height(root.left) - height(root.right);

        return diff <= 1 && diff >= -1
                && isBalanced(root.left)
                && isBalanced(root.right);
    }

    public int height(TreeNode node) {

        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }
}
```

---

## 🔍 Breakdown

| Code | What it does |
|---|---|
| `if (root == null) return true` | Base case: an empty tree is balanced |
| `height(root.left) - height(root.right)` | Height difference at the current node |
| `diff <= 1 && diff >= -1` | Current node is balanced |
| `isBalanced(root.left)` | Checks every node on the left |
| `isBalanced(root.right)` | Checks every node on the right |
| `return -1` in `height` | Height is counted in edges, so a leaf has height 0 |

---

## ⚠️ Common Mistake

Checking only the root:

```java
return diff <= 1 && diff >= -1;
```

The root's two sides can have equal height while a node below is unbalanced:

```
        1
       / \
      2   2
     /     \
    3       3
   /         \
  4           4
```

Fix: also call `isBalanced` on both children.

---

## ⏱️ Time Complexity

- **Time:** O(n log n) for a balanced tree. Heights are recalculated, so some unbalanced shapes can cost more.
- **Space:** O(h) for the recursion stack, where `h` is the tree height.
- An O(n) version can find height and check balance in one pass.

---

## 🔑 Key Learnings

- A tree rule that applies to every node needs recursion on both children
- `&&` requires all three conditions to be true
- Passing the sample cases (**Run**) is not the same as passing all tests (**Submit**)
