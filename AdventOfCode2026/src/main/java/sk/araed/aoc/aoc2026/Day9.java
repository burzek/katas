package sk.araed.aoc.aoc2026;

import java.util.Map;

class Day9 {

  class In {
    private static Map<Integer, Character> iMap =
        Map.of(3, 'L', 5, '|', 9, 'J', 6, 'F', 10, '-', 12, '7');
    boolean[] inputs;
    int r,c;

    public In (char[][] board, int r, int c) {
      this.r = r;
      this.c = c;
      inputs = mapInputs(board);
    }
    private boolean[] mapInputs(char[][] board) {
      //top
      boolean top =
          board[r - 1][c] == '|' ||
              board[r - 1][c] == 'F' ||
              board[r - 1][c] == '7';
      boolean right =
          board[r][c + 1] == '-' ||
              board[r][c + 1] == 'J' ||
              board[r][c + 1] == '7';
      boolean bottom =
          board[r + 1][c] == '|' ||
              board[r + 1][c] == 'J' ||
              board[r + 1][c] == 'L';
      boolean left =
          board[r][c - 1] == '-' ||
              board[r][c - 1] == 'F' ||
              board[r][c - 1] == 'L';
      return new boolean[] {top, right, bottom, left};
    }

    boolean top() {
      return inputs[0];
    }
    boolean right() {
      return inputs[1];
    }
    boolean bottom() {
      return inputs[2];
    }
    boolean left() {
      return inputs[3];
    }

    char get(char[][] board) {
      if (board[r - 1][c] == '#') {

      } else if (board[r][c + 1] == '#') {

      } else if (board[r + 1][c] == '#') {

      } else if (board[r][c - 1] == '#') {

      } else {
        int iVal = (left() ? 8 : 0) + (bottom() ? 4 : 0) + (right() ? 2 : 0) + (top() ? 1 : 0);
        return iMap.getOrDefault(iVal, '.');
      }
      return 'x';
    }

  }
  static void main(String[] args) {

    char[][] board = AocHelper.readInputToMat("/day9.input");
    Day9 day9 = new Day9();
    System.out.println("day9(1) = " + day9.runPart1(board));
  }



  private long runPart1(char[][] board) {
    int rows = board.length;
    int cols = board[0].length;
    //rohy
    board[0][0] = board[0][0] == '.' ? 'F' : board[0][0];
    board[0][cols - 1] = board[0][cols - 1] == '.' ? '7' : board[0][cols - 1];
    board[rows - 1][0] = board[rows - 1][0] == '.' ? 'L' : board[rows - 1][0];
    board[rows - 1][cols - 1] = board[rows - 1][cols - 1] == '.' ? 'J' : board[rows - 1][cols - 1];
    //line 0
    for (int c = 1; c < cols; c++) {

    }

    for (int r = 1; r < rows - 1; r++) {
      for (int c = 1; c < cols - 1; c++) {
        if (board[r][c] != '.') {
          continue;
        }
        In in = new In(board, r, c);
        board[r][c] = in.get(board);
      }
    }


    return 0;
  }



}
