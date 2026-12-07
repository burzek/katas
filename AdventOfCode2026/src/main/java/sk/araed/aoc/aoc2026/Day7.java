package sk.araed.aoc.aoc2026;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.swing.text.Position;

class Day7 {

  record Pos (String code, int row, int col) {}
  record PosRel (String code, String from, int dRow, int dCol) {}
  record PosMid (String code, String from, String to) {}

  static void main(String[] args) {

    Day7 day7 = new Day7();
    String[] lines = AocHelper.readInputToLines("/day7.input");
    Pos p = day7.runPart1(lines);
    System.out.println("day7(1) = (" + p.row + "," + p.col + ")");


  }

  private Pos runPart1(String[] lines) {
    Map<String, Pos> positions = new HashMap<>();
    LinkedList<PosRel> rels = new LinkedList<>();
    LinkedList<PosMid> mids = new LinkedList<>();

    parseDefinitions(lines, positions, rels, mids);
    while (!rels.isEmpty() && !mids.isEmpty()) {
      Iterator<PosRel> iter = rels.iterator();
      while (iter.hasNext()) {
        PosRel r = iter.next();
        Pos master = positions.get(r.from);
        if (master != null) {
          Pos p = new Pos(r.code, master.row + r.dRow, master.col + r.dCol);
          positions.put(p.code, p);
          iter.remove();
        }
      }
      Iterator<PosMid> midIter = mids.iterator();
      while (midIter.hasNext()) {
        PosMid m = midIter.next();
        Pos masterF = positions.get(m.from);
        Pos masterT = positions.get(m.to);
        if (masterF != null && masterT != null) {
          Pos p = new Pos(m.code, (masterF.row + masterT.row) / 2, (masterF.col + masterT.col) / 2);
          positions.put(p.code, p);
          midIter.remove();
        }
      }

      if (positions.containsKey("SHOVEL")) {
        return positions.get("SHOVEL");
      }

    }

    return null;
  }

  private static void parseDefinitions(String[] lines,
      Map<String, Pos> positions,
      LinkedList<PosRel> rels,
      LinkedList<PosMid> mids) {
    for (String s : lines) {
      if (s.contains("is at")) {
        //E is at 10379,13888
        String[] defs = s.split("[ ,]");
        Pos p = new Pos(defs[0], Integer.parseInt(defs[3]), Integer.parseInt(defs[4]));
        positions.put(p.code, p);
      } else if (s.contains("from")) {
        //B is +17,-161 from A
        String[] defs = s.split("[ ,]");
        rels.add(new PosRel(defs[0], defs[5], Integer.parseInt(defs[2]), Integer.parseInt(defs[3])));
      } else if (s.contains("between")) {
        //D is between E and B
        String[] defs = s.split(" ");
        mids.add(new PosMid(defs[0], defs[3].trim(), defs[5].trim()));
      } else {
        throw new IllegalArgumentException("invalid line:" + s);
      }
    }
  }

}
