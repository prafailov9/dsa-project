package com.ntros.alg.fallingsand;

import java.util.Random;

public class FallingSand {


  private static final Random rng = new Random();
  private static final Cell[][] GRID = new Cell[5][5];

  private static void fillGrid() {
    for (int i = 0; i < GRID.length; i++) {
      for (int j = 0; j < GRID[0].length; j++) {
        int randomIndex = rng.nextInt(Type.values().length - 1);
        Cell cell = new Cell(Type.values()[randomIndex], 100, false);
        GRID[i][j] = cell;
      }
    }
  }

  private static void printGrid() {
    for (Cell[] cells : GRID) {
      for (int j = 0; j < GRID[0].length; j++) {
        System.out.printf("%s\n", cells[j]);
      }
    }

  }

  public static void main(String[] args) {
//    Thread world = new Thread();

    fillGrid();
    printGrid();

  }

  static void tick() {
    for (int i = 0; i < GRID.length; i++) {
      for (int j = 0; j < GRID[0].length; j++) {

      }
    }
  }

  private enum Type {
    EMPTY, SAND, WATER, OIL, FIRE, STONE, ACID, ASH
  }

  private static final class Cell {

    Type type;
    int hp;
    boolean updated;

    Cell(Type type, int hp, boolean updated) {
      this.type = type;
      this.hp = hp;
      this.updated = updated;
    }

    @Override
    public String toString() {
      return String.format("[%s, %s, %s]", type, hp, updated);
    }


  }

}
