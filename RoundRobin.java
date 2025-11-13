import java.util.*;

class RoundRobin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of processes: ");
        int n = sc.nextInt();
        int pid[] = new int[n], at[] = new int[n], bt[] = new int[n], rt[] = new int[n];
        int ct[] = new int[n], tat[] = new int[n], wt[] = new int[n];
        
        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("AT BT for P" + pid[i] + ": ");
            at[i] = sc.nextInt(); bt[i] = sc.nextInt(); rt[i] = bt[i];
        }
        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();

        int time = 0, completed = 0;
        Queue<Integer> q = new LinkedList<>();
        boolean inQueue[] = new boolean[n];
        
        q.add(0); inQueue[0] = true;

        while (completed < n) {
            if (q.isEmpty()) { time++; for (int i = 0; i < n; i++) if (!inQueue[i] && at[i] <= time) { q.add(i); inQueue[i] = true; } continue; }
            int i = q.poll();
            int exec = Math.min(tq, rt[i]);
            time += exec; rt[i] -= exec;

            for (int j = 0; j < n; j++)
                if (!inQueue[j] && at[j] <= time && rt[j] > 0) { q.add(j); inQueue[j] = true; }

            if (rt[i] > 0) q.add(i);
            else {
                ct[i] = time;
                tat[i] = ct[i] - at[i];
                wt[i] = tat[i] - bt[i];
                completed++;
            }
        }

        double avgTAT = 0, avgWT = 0;
        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            avgTAT += tat[i]; avgWT += wt[i];
            System.out.println(pid[i]+"\t"+at[i]+"\t"+bt[i]+"\t"+ct[i]+"\t"+tat[i]+"\t"+wt[i]);
        }
        System.out.printf("\nAvg TAT: %.2f\nAvg WT: %.2f", avgTAT/n, avgWT/n);
    }
}
