package com.ntros.alg.tree.builder;

import com.ntros.alg.tree.node.TreeNode;

public interface TreeBuilder<E> {

  TreeNode<E> build(E... items);

}
