package com.ntros.alg.tree.node;

public class TreeNode<E> {

  private E value;
  private TreeNode<E> left;
  private TreeNode<E> right;

  public TreeNode() {

  }

  public TreeNode(E value) {
    this.value = value;
  }

  public TreeNode(E value, TreeNode<E> left, TreeNode<E> right) {
    this(value);

    this.left = left;
    this.right = right;
  }

  public E getValue() {
    return value;
  }

  public TreeNode<E> getLeft() {
    return left;
  }

  public TreeNode<E> getRight() {
    return right;
  }

  public void setValue(E val) {
    value = val;
  }

  public void setLeft(TreeNode<E> left) {
    this.left = left;
  }

  public void setRight(TreeNode<E> right) {
    this.right = right;
  }


}
