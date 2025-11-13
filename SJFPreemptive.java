import java.util.*;

class SJFPreemptive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no. of processes: ");
        int n = sc.nextInt();
        int at[] = new int[n], bt[] = new int[n], rt[] = new int[n];
        int ct[] = new int[n], tat[] = new int[n], wt[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("AT BT for P" + (i+1) + ": ");
            at[i] = sc.nextInt(); bt[i] = sc.nextInt(); rt[i] = bt[i];
        }

        int complete = 0, t = 0, min = Integer.MAX_VALUE, shortest = 0;
        boolean check = false;
        while (complete != n) {
            for (int i = 0; i < n; i++)
                if (at[i] <= t && rt[i] < min && rt[i] > 0) {
                    shortest = i; min = rt[i]; check = true;
                }
            if (!check) { t++; continue; }
            rt[shortest]--; min = rt[shortest] == 0 ? Integer.MAX_VALUE : rt[shortest];
            if (rt[shortest] == 0) {
                complete++; check = false;
                ct[shortest] = t + 1;
                tat[shortest] = ct[shortest] - at[shortest];
                wt[shortest] = tat[shortest] - bt[shortest];
            }
            t++;
        }

        double avgTAT = 0, avgWT = 0;
        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            avgTAT += tat[i]; avgWT += wt[i];
            System.out.println((i+1)+"\t"+at[i]+"\t"+bt[i]+"\t"+ct[i]+"\t"+tat[i]+"\t"+wt[i]);
        }
        System.out.printf("\nAvg TAT: %.2f\nAvg WT: %.2f", avgTAT/n, avgWT/n);
    }
}
