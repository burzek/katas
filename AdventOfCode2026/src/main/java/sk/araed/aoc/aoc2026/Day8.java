package sk.araed.aoc.aoc2026;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.apache.commons.codec.binary.StringUtils;

class Day8 {

  static void main(String[] args) {

    Day8 day8 = new Day8();
    System.out.println("day7(1) = " + day8.runPart1());
  }

  private String runPart1() {
    StringBuffer seed = new StringBuffer("pwbtjcvn");
    int passFrom = 1344;
    int passLen = 16;
    int minLen =  passLen + passFrom;
    int pos = 0;
    while (seed.length() < minLen) {
      seed = seed.append(new StringBuilder(seed.substring(pos, 2 * pos + 1)).reverse());
      pos++;
    }
    return seed.substring(passFrom - 1, passFrom + passLen - 1);
  }



}
