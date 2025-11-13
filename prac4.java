import java.util.*;

public class prac4 {
    public static void main(String[] a){
        int ref[] = {7,0,1,2,0,3,0,4,2,3,0,3,2,1,2,0,1,7,0,1};
        int cap = 3;
        System.out.println("--- FIFO Page Replacement ---");
        fifo(ref, cap);
        System.out.println("\n--- LRU Page Replacement ---");
        lru(ref, cap);
    }

    static void fifo(int ref[], int cap){
        Queue<Integer> q = new LinkedList<>();
        int faults = 0;
        for(int p : ref){
            if(!q.contains(p)){
                faults++;
                if(q.size()==cap) q.poll();
                q.offer(p);
            }
            System.out.println("Page "+p+" → "+q);
        }
        System.out.println("Total Page Faults (FIFO): "+faults);
    }

    static void lru(int ref[], int cap){
        List<Integer> mem = new ArrayList<>();
        int faults = 0;
        for(int p : ref){
            if(mem.contains(p)){
                mem.remove(Integer.valueOf(p));
            } else {
                faults++;
                if(mem.size()==cap) mem.remove(0);
            }import java.util.*;

class FCFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of processes: ");
        int n = sc.nextInt();
        int pid[] = new int[n], at[] = new int[n], bt[] = new int[n];
        int ct[] = new int[n], tat[] = new int[n], wt[] = new int[n];
        double avgTAT = 0, avgWT = 0;

        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("AT BT for P" + pid[i] + ": ");
            at[i] = sc.nextInt();
            bt[i] = sc.nextInt();
        }

        int time = 0;
        for (int i = 0; i < n; i++) {
            if (time < at[i]) time = at[i];
            ct[i] = time + bt[i];
            time = ct[i];
            tat[i] = ct[i] - at[i];
            wt[i] = tat[i] - bt[i];
            avgTAT += tat[i];
            avgWT += wt[i];
        }

        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++)
            System.out.println(pid[i] + "\t" + at[i] + "\t" + bt[i] + "\t" + ct[i] + "\t" + tat[i] + "\t" + wt[i]);

        System.out.printf("\nAvg TAT: %.2f\nAvg WT: %.2f", avgTAT / n, avgWT / n);
    }
}

            mem.add(p);
            System.out.println("Page "+p+" → "+mem);
        }
        System.out.println("Total Page Faults (LRU): "+faults);
    }
}
