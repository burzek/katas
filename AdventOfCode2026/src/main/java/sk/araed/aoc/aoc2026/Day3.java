package sk.araed.aoc.aoc2026;


public class Day3 {

  private class Node {
    int value;
    Node next;
  }
  private class Linked {
    Node head;
    void add(int value) {
      Node n = new Node();
      n.value = value;
      if (head == null) {
        head = n;
      } else {
        Node iter = head;
        while (iter.next != null) {
          iter = iter.next;
        }
        iter.next = n;
      }
    }
  }

  public static void main(String[] args) {
    Day3 day3 = new Day3();
    char[][] input = AocHelper.readInputToMat("/day3.input");
    System.out.println("day2(1) = " + day3.runPart1(input));

  }

  private long runPart1(final char[][] input) {
    int count = 0;
    for (int r = 0; r < input.length ; r++) {
      final Linked row = new Linked();
      for (int c = 0; c < input.length; c++) {
        if (input[r][c] == '#') {
          row.add(c);
        }
      }
      if (row.head == null) {
        continue;
      }

      Node cur = row.head;
      while (cur != null) {
        Node iter = cur.next;
        while (iter != null) {
          count += isSquare(input, r, cur.value, iter.value - cur.value);
          iter = iter.next;
        }
        cur = cur.next;
      }
    }

    return count;
  }

  private int isSquare(char[][] input, int row, int col, int len) {
    return (row + len < input.length) &&
        (input[row + len][col] == '#' && input[row + len][col + len] == '#') ? 1 : 0;
  }
}
