import java.util.*;

class OptimalPageReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of frames: ");
        int f = sc.nextInt();
        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();

        int pages[] = new int[n];
        System.out.println("Enter page reference string:");
        for (int i = 0; i < n; i++) pages[i] = sc.nextInt();

        List<Integer> frames = new ArrayList<>();
        int pageFaults = 0;

        for (int i = 0; i < n; i++) {
            int p = pages[i];
            if (!frames.contains(p)) {  // page fault
                if (frames.size() < f)
                    frames.add(p);
                else {
                    int farthest = -1, idx = -1;
                    for (int j = 0; j < frames.size(); j++) {
                        int nextUse = Integer.MAX_VALUE;
                        for (int k = i + 1; k < n; k++)
                            if (frames.get(j) == pages[k]) { nextUse = k; break; }
                        if (nextUse > farthest) { farthest = nextUse; idx = j; }
                    }
                    frames.set(idx, p);
                }
                pageFaults++;
            }
            System.out.println("Frames: " + frames);
        }

        System.out.println("\nTotal Page Faults = " + pageFaults);
    }
}
