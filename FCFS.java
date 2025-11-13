import java.util.*;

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
            if (time < at[i]) 
            time = at[i];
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
