package sk.araed.aoc.aoc2026;


public class Day2 {

  public static void main(String[] args) {
    Day2 day2 = new Day2();
    String[] input = AocHelper.readInputToLines("/day2.input");
    System.out.println("day2(1) = " + day2.runPart1(input[0]));
    System.out.println("day2(2) = " + day2.runPart2(input));
  }

  private int getColorIndex(char c) {
    return switch (c) {
      case 'r' -> 0;
      case 'o' -> 1;
      case 'y' -> 2;
      case 'g' -> 3;
      case 'b' -> 4;
      case 'v' -> 5;
      default -> throw new IllegalStateException("Unexpected value: " + c);
    };
  }
  private long runPart1(final String input) {
    int sum = 0;
    int ci = 0;
    //scan line char by char
    for (char c : input.toCharArray()) {
      int val = getColorIndex(c);
      int steps = val <= ci ? (val - ci) + 6 : val - ci;
      sum += steps;
      ci = (ci + steps) % 6;
    }
    return sum;




  }

  private long runPart2(final String[] input) {
    long count = 0;
    return count;
  }





}
