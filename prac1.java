import java.util.*;

public class prac1 {
    static Map<String,Integer> sym = new HashMap<>();
    static Map<String,String> reg = Map.of("AREG","1","BREG","2");
    static Map<String,String> op = Map.of(
        "MOV","01","ADD","02","SUB","03","JMP","04",
        "START","AD01","END","AD02","WORD","DL01","RESW","DL02");
    static List<String> ic = new ArrayList<>();

    static void pass1(String[] src){
        int lc=0;
        for(String l:src){
            String[] p=l.trim().split("\\s+");
            String lab="",opc="",opr="";
            if(p.length==3){lab=p[0];opc=p[1];opr=p[2];}
            else if(p.length==2){opc=p[0];opr=p[1];}
            else if(p.length==1){opc=p[0];}

            if(opc.equals("START")){lc=Integer.parseInt(opr);ic.add("(AD,01) (C,"+opr+")");continue;}
            if(!lab.isEmpty()) sym.put(lab,lc);
            if(!op.containsKey(opc)) continue;

            if(opc.equals("WORD")){ic.add("(DL,01) (C,"+opr+")");lc++;}
            else if(opc.equals("RESW")){ic.add("(DL,02) (C,"+opr+")");lc+=Integer.parseInt(opr);}
            else if(opc.equals("END")){ic.add("(AD,02)");break;}
            else{
                String r="0", s="";
                if(opr.contains(",")){String[] t=opr.split(","); r=reg.getOrDefault(t[0],"0"); s=t[1];}
                else s=opr;
                if(!sym.containsKey(s)) sym.put(s,-1);
                ic.add("(IS,"+op.get(opc)+") (R,"+r+") (S,"+s+")");lc++;
            }
        }
        int addr=lc; for(var x:sym.entrySet()) if(x.getValue()==-1) sym.put(x.getKey(),addr++);
    }

    static void pass2(){
        for(String l:ic){
            if(l.startsWith("(IS")){
                String[] p=l.split("\\) \\(");
                String o=p[0].substring(4), r=p[1].substring(2,3);
                String s=p[2].substring(2,p[2].length()-1);
                System.out.println(o+" "+r+" "+sym.get(s));
            } else if(l.startsWith("(DL,01)")) System.out.println(l.replaceAll("\\D+",""));
        }
    }

    public static void main(String[] a){
        String[] src={
            "START 100",
            "LOOP MOV AREG,NUM",
            "ADD AREG,ONE",
            "SUB AREG,TWO",
            "JMP LOOP",
            "NUM WORD 5",
            "ONE WORD 1",
            "TWO WORD 2",
            "END"
        };
        System.out.println("----PASS1----"); pass1(src);
        ic.forEach(System.out::println);
        System.out.println("\nSYMTAB:"); sym.forEach((k,v)->System.out.println(k+" "+v));
        System.out.println("\n----PASS2----"); pass2();
    }
}
