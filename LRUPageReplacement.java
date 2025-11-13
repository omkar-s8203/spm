import java.util.*;

class LRUPageReplacement {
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

        for (int p : pages) {
            if (!frames.contains(p)) { // page fault
                if (frames.size() == f)
                    frames.remove(0); // remove least recently used
                pageFaults++;
            } else {
                frames.remove((Integer)p); // move accessed page to end
            }
            frames.add(p);
            System.out.println("Frames: " + frames);
        }

        System.out.println("\nTotal Page Faults = " + pageFaults);
    }
}
