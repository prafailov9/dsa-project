package com.ntros.alg.recursion;

import static com.ntros.alg.recursion.SubsetsAlgorithms.subsets;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SubsetsAlgorithmsTest {

  @Test
  public void subsetsReturnnTest() {
    var res = subsets(new int[] {1, 2}, 0);
  }

}