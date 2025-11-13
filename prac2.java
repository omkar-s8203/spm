import java.util.*;

public class prac2 {
    static class Macro {
        String name;
        List<String> body = new ArrayList<>();
        Macro(String n) { name = n; }
    }

    static Map<String, Macro> MNT = new LinkedHashMap<>();
    static List<String> MDT = new ArrayList<>();
    static List<String> IC = new ArrayList<>();

    // ---------- PASS 1 ----------
    static void pass1(String[] src) {
        boolean inMacro = false;
        Macro curr = null;

        for (String line : src) {
            line = line.trim();
            if (line.equalsIgnoreCase("MACRO")) { inMacro = true; continue; }
            if (inMacro && curr == null) { 
                String name = line.split("\\s+")[0];
                curr = new Macro(name);
                MNT.put(name, curr);
                continue;
            }
            if (line.equalsIgnoreCase("MEND")) {
                inMacro = false;
                MNT.get(curr.name).body.add("MEND");
                MDT.addAll(curr.body);
                curr = null;
                continue;
            }
            if (inMacro && curr != null) curr.body.add(line);
            else IC.add(line);  // Normal line (not macro definition)
        }
    }

    // ---------- PASS 2 ----------
    static void pass2() {
        System.out.println("\nExpanded Code:");
        for (String line : IC) {
            String[] parts = line.split("\\s+");
            if (MNT.containsKey(parts[0])) { // Macro call
                for (String stmt : MNT.get(parts[0]).body) {
                    if (!stmt.equals("MEND")) System.out.println(stmt);
                }
            } else System.out.println(line);
        }
    }

    public static void main(String[] args) {
        String[] src = {
            "MACRO",
            "INCR &A",
            "ADD &A, ONE",
            "MEND",
            "START",
            "MOV AREG, NUM",
            "INCR AREG",
            "END"
        };

        System.out.println("---- PASS 1 ----");
        pass1(src);

        System.out.println("MNT (Macro Name Table):");
        MNT.forEach((k,v)->System.out.println(k+" -> MDT entries: "+v.body.size()));

        System.out.println("\nMDT (Macro Definition Table):");
        MDT.forEach(System.out::println);

        System.out.println("\nIntermediate Code (without macros):");
        IC.forEach(System.out::println);

        System.out.println("\n---- PASS 2 ----");
        pass2();
    }
}
