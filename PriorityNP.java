import java.util.*;

class PriorityNP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of processes: ");
        int n = sc.nextInt();
        int pid[] = new int[n], at[] = new int[n], bt[] = new int[n], pr[] = new int[n];
        int ct[] = new int[n], tat[] = new int[n], wt[] = new int[n];
        double avgTAT = 0, avgWT = 0;

        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.print("AT BT Priority for P" + pid[i] + ": ");
            at[i] = sc.nextInt(); bt[i] = sc.nextInt(); pr[i] = sc.nextInt();
        }

        boolean done[] = new boolean[n];
        int time = 0, completed = 0;
        while (completed < n) {
            int idx = -1, minPr = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++)
                if (!done[i] && at[i] <= time && pr[i] < minPr) {
                    minPr = pr[i]; idx = i;
                }
            if (idx == -1) { time++; continue; }

            time += bt[idx];
            ct[idx] = time;
            tat[idx] = ct[idx] - at[idx];
            wt[idx] = tat[idx] - bt[idx];
            done[idx] = true; completed++;
            avgTAT += tat[idx]; avgWT += wt[idx];
        }

        System.out.println("\nPID\tAT\tBT\tPR\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++)
            System.out.println(pid[i]+"\t"+at[i]+"\t"+bt[i]+"\t"+pr[i]+"\t"+ct[i]+"\t"+tat[i]+"\t"+wt[i]);
        System.out.printf("\nAvg TAT: %.2f\nAvg WT: %.2f", avgTAT/n, avgWT/n);
    }
}
