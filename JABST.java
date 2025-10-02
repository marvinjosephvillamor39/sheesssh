package LabExam;
import java.util.*;

class EmergencyCase {
    String description;
    String location;
    int priority;

    public EmergencyCase(String d, String l, int p) {
        description = d;
        location = l;
        priority = p;
    }

    public String toString() {
        return "[Case: " + description + ", Location: " + location + ", Priority: " + priority + "]";
    }
}

class MinHeap {
    private List<EmergencyCase> heap = new ArrayList<>();

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return 2 * i + 1; }
    private int right(int i) { return 2 * i + 2; }

    private void swap(int i, int j) {
        EmergencyCase temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void insert(EmergencyCase c) {
        heap.add(c);
        int i = heap.size() - 1;
        while (i > 0 && heap.get(parent(i)).priority > heap.get(i).priority) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    private void heapify(int i) {
        int l = left(i), r = right(i), smallest = i;
        if (l < heap.size() && heap.get(l).priority < heap.get(smallest).priority) smallest = l;
        if (r < heap.size() && heap.get(r).priority < heap.get(smallest).priority) smallest = r;
        if (smallest != i) {
            swap(i, smallest);
            heapify(smallest);
        }
    }

    public EmergencyCase extractMin() {
        if (heap.isEmpty()) return null;
        EmergencyCase root = heap.get(0);
        heap.set(0, heap.get(heap.size() - 1));
        heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) heapify(0);
        return root;
    }

    public void display() {
        for (EmergencyCase c : heap) System.out.println(c);
    }
}

class BSTNode {
    EmergencyCase data;
    BSTNode left, right;
    public BSTNode(EmergencyCase d) { data = d; }
}

class EmergencyBST {
    BSTNode root;

    public void insert(EmergencyCase c) {
        root = insertRec(root, c);
    }

    private BSTNode insertRec(BSTNode node, EmergencyCase c) {
        if (node == null) return new BSTNode(c);
        if (c.priority < node.data.priority) node.left = insertRec(node.left, c);
        else node.right = insertRec(node.right, c);
        return node;
    }

    public void inorder() { inorderRec(root); }

    private void inorderRec(BSTNode node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.println(node.data);
            inorderRec(node.right);
        }
    }
}

public class JABST {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MinHeap heap = new MinHeap();
        EmergencyBST bst = new EmergencyBST();

        while (true) {
        	System.out.println("----Emergency Response System----");
            System.out.println("\n1. Add Case");
            System.out.println("2. Show Cases (Heap)");
            System.out.println("3. Show Cases (BST Sorted)");
            System.out.println("4. Process Urgent Case");
            System.out.println("5. Exit");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) {
                System.out.print("Description: ");
                String d = sc.nextLine();
                System.out.print("Location: ");
                String l = sc.nextLine();
                System.out.print("Priority (smaller = urgent/rate it): ");
                int p = sc.nextInt();
                EmergencyCase c = new EmergencyCase(d, l, p);
                heap.insert(c);
                bst.insert(c);
            } else if (ch == 2) {
                heap.display();
            } else if (ch == 3) {
                bst.inorder();
            } else if (ch == 4) {
                EmergencyCase urgent = heap.extractMin();
                if (urgent != null) System.out.println("Processing " + urgent);
                else System.out.println("No cases to process.");
            } else if (ch == 5) break;
        }
        sc.close();
    }
}
