import java.util.*;

class P {
    int id, at, bt, rt, pr, ct, tat, wt;
    P(int i,int a,int b,int p){id=i;at=a;bt=b;rt=b;pr=p;}
}

public class prac3 {
    public static void main(String[] a){
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("\n1.FCFS  2.SJF(Pre)  3.Priority  4.RoundRobin  5.Exit");
            int ch=sc.nextInt(); if(ch==5) break;
            System.out.print("No. of processes: "); int n=sc.nextInt();
            List<P> ps=new ArrayList<>();
            for(int i=0;i<n;i++){
                System.out.print("AT BT PR for P"+i+": ");
                ps.add(new P(i,sc.nextInt(),sc.nextInt(),sc.nextInt()));
            }
            switch(ch){
                case 1->fcfs(ps);
                case 2->sjf(ps);
                case 3->priority(ps);
                case 4->{System.out.print("Quantum: "); rr(ps,sc.nextInt());}
            }
        }
    }

    // ---------- FCFS ----------
    static void fcfs(List<P> p){
        p.sort(Comparator.comparingInt(x->x.at));
        int t=0; for(P x:p){if(t<x.at)t=x.at; t+=x.bt; x.ct=t;}
        print(p);
    }

    // ---------- SJF (Preemptive) ----------
    static void sjf(List<P> p){
        int n=p.size(), done=0,t=0;
        while(done<n){
            List<P> ready=new ArrayList<>();
            for(P x:p) if(x.at<=t && x.rt>0) ready.add(x);
            if(!ready.isEmpty()){
                P cur=Collections.min(ready,Comparator.comparingInt(x->x.rt));
                cur.rt--; t++;
                if(cur.rt==0){cur.ct=t; done++;}
            } else t++;
        } print(p);
    }

    // ---------- Priority (Non-Preemptive) ----------
    static void priority(List<P> p){
        int t=0,done=0,n=p.size();
        while(done<n){
            List<P> ready=new ArrayList<>();
            for(P x:p) if(x.at<=t && x.ct==0) ready.add(x);
            if(!ready.isEmpty()){
                P cur=Collections.min(ready,Comparator.comparingInt(x->x.pr));
                if(t<cur.at)t=cur.at; t+=cur.bt; cur.ct=t; done++;
            } else t++;
        } print(p);
    }

    // ---------- Round Robin ----------
    static void rr(List<P> p,int q){
        p.sort(Comparator.comparingInt(x->x.at));
        Queue<P> qn=new LinkedList<>(); int t=0,i=0,n=p.size(),done=0;
        while(done<n){
            while(i<n && p.get(i).at<=t) qn.offer(p.get(i++));
            if(!qn.isEmpty()){
                P cur=qn.poll(); int run=Math.min(q,cur.rt);
                cur.rt-=run; t+=run;
                while(i<n && p.get(i).at<=t) qn.offer(p.get(i++));
                if(cur.rt==0){cur.ct=t; done++;} else qn.offer(cur);
            } else t++;
        } print(p);
    }

    // ---------- Print ----------
    static void print(List<P> p){
        double T=0,W=0; System.out.println("PID\tAT\tBT\tCT\tTAT\tWT");
        for(P x:p){x.tat=x.ct-x.at; x.wt=x.tat-x.bt;
            T+=x.tat; W+=x.wt;
            System.out.printf("P%d\t%d\t%d\t%d\t%d\t%d\n",x.id,x.at,x.bt,x.ct,x.tat,x.wt);}
        int n=p.size();
        System.out.printf("Avg TAT=%.2f  Avg WT=%.2f\n",T/n,W/n);
    }
}
