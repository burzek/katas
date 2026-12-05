package sk.araed.aoc.aoc2026;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

class Day5 {
  enum Code {
    NUMBER,
    MUL,
    DIV,
    REPLACE,
    OCT,
    BKSP
  };

  private static class Operation {

    public Operation(Code code) {
      this.code = code;
    }
    public Operation(Code code, int op1) {
      this.code = code;
      this.op1 = op1;
    }
    public Operation(Code code, int op1, int op2) {
      this.code = code;
      this.op1 = op1;
      this.op2 = op2;
    }

    Code code;
    int op1,op2;

    int apply(int value) {
      return switch (code) {
        case NUMBER -> value * 10 + op1;
        case MUL -> value * op1;
        case DIV -> value / op1;
        case REPLACE -> Integer.parseInt(String.valueOf(value).replace((char) ('0' + op1), (char) ('0' + op2)));
        case OCT -> Integer.parseInt(Integer.toOctalString(value));
        case BKSP -> value / 10;
      };
    }
  }


  static void main(String[] args) {

    List<Operation> operations = List.of(
        new Operation(Code.MUL, 9),
        new Operation(Code.OCT),
        new Operation(Code.REPLACE, 1,9),
        new Operation(Code.BKSP),
        new Operation(Code.DIV, 2),
        new Operation(Code.NUMBER, 9),
        new Operation(Code.REPLACE, 0, 6),
        new Operation(Code.NUMBER, 4),
        new Operation(Code.MUL, 5)
    );


    Set<Integer> results = new HashSet<>();
    for (Operation op1: operations) {
      for (Operation op2 : operations) {
        for (Operation op3 : operations) {
          int result = 0;
          result = op1.apply(op2.apply(op3.apply(result)));
          results.add(result);
        }
      }
    }
    System.out.println("day2(1) = " + results.stream().reduce(Integer::sum));

  }

}
