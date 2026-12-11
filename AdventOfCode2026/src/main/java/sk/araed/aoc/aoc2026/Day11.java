package sk.araed.aoc.aoc2026;

public class Day11 {

  enum Operator {
    PLUS, MINUS, GT, LT
  }


  private static class MathProc {

    private long op1;
    private long op2;
    private Operator oper;
    private long cond;
    private Operator condOper;

    long apply(String line, long acc) {
      parse(line, acc);
      if (condOper == null ||
          (condOper == Operator.GT && acc > cond) ||
          (condOper == Operator.LT && acc < cond)) {
        return switch (oper) {
          case PLUS -> op1 + op2;
          case MINUS -> op1 - op2;
          default -> throw new IllegalArgumentException("invalid op:" + oper);
        };
      } else {
        return acc;
      }
    }

    private void parse(String line, long acc) {
      String[] ops = line.split(" ");
      cond = 0L;
      condOper = null;

      if (ops[2].equals("acc")) {
        op1 = acc;
        op2 = Long.parseLong(ops[4].trim());
      } else {
        op1 = Long.parseLong(ops[2].trim());
        op2 = acc;
      }
      oper = switch (ops[3]) {
        case "+" -> Operator.PLUS;
        case "-" -> Operator.MINUS;
        default -> throw new IllegalStateException("Unexpected value: " + ops[3]);
      };
      if (ops.length > 5) {
        condOper = switch (ops[7]) {
          case "<" -> Operator.LT;
          case ">" -> Operator.GT;
          default -> throw new IllegalArgumentException("invalid cond op:" + ops[7]);
        };
        cond = Long.parseLong(ops[8]);
      }
    }
  }

  static void main(String[] args) {
    String[] instr = AocHelper.readInputToLines("/day11.input");
    Day11 day11 = new Day11();
    System.out.println("day11(1) = " + day11.runPart1(instr));
  }

  private long runPart1(String[] instr) {
    long acc = 2026L;
    MathProc mp = new MathProc();
    for (String line : instr) {
      acc = mp.apply(line, acc);
    }
    return acc;
  }
}