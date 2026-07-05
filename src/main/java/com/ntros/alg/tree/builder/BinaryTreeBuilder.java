package com.ntros.alg.tree.builder;

import com.ntros.alg.tree.node.TreeNode;
import java.util.ArrayDeque;
import java.util.Queue;

public class BinaryTreeBuilder<E> implements TreeBuilder<E> {


  @SafeVarargs
  @Override
  public final TreeNode<E> build(E... items) {
    if (items.length == 0 || items[0] == null) {
      return null;
    }

    TreeNode<E> root = new TreeNode<>(items[0]);
    Queue<TreeNode<E>> q = new ArrayDeque<>();
    q.add(root);

    int i = 1;
    while (i < items.length && !q.isEmpty()) {
      TreeNode<E> curr = q.poll();

      if (items[i] != null) {
        curr.setLeft(new TreeNode<>(items[i]));
        q.add(curr.getLeft());
      }
      i++;

      if (i < items.length && items[i] != null) {
        curr.setRight(new TreeNode<>(items[i]));
        q.add(curr.getRight());
      }
      i++;
    }

    return root;
  }
}
