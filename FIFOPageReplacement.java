import java.util.*;

class FIFOPageReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of frames: ");
        int f = sc.nextInt();
        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();

        int pages[] = new int[n];
        System.out.println("Enter page reference string:");
        for (int i = 0; i < n; i++) pages[i] = sc.nextInt();

        Queue<Integer> q = new LinkedList<>();
        Set<Integer> s = new HashSet<>();
        int pageFaults = 0;

        for (int i = 0; i < n; i++) {
            if (!s.contains(pages[i])) {   // Page Fault
                if (s.size() == f) {       // Remove oldest page
                    int removed = q.poll();
                    s.remove(removed);
                }
                s.add(pages[i]);
                q.add(pages[i]);
                pageFaults++;
            }
            System.out.println("Frame: " + q + "  (Page: " + pages[i] + ")");
        }

        System.out.println("\nTotal Page Faults: " + pageFaults);
    }
}
