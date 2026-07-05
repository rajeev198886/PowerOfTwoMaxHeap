import java.util.ArrayList;
import java.util.Collections;
import java.util.NoSuchElementException;

public class PowerOfTwoMaxHeap {

    private final int branchFactor;

    // Heap storage
    private final ArrayList<Integer> heap;

    // Constructor
    public PowerOfTwoMaxHeap(int childrenPower) {

        if (childrenPower < 0) {
            throw new IllegalArgumentException("childrenPower cannot be negative.");
        }

       this.branchFactor = 1 << childrenPower;
       this.heap = new ArrayList<>();
       }

    // Returns parent index
    private int getParentIndex(int index) {
        return (index - 1) / branchFactor;
    }

    // Returns first child index
    private int getFirstChildIndex(int index) {
        return index * branchFactor + 1;
    }

    // Insert a new value
    public void insert(int value) {

        heap.add(value);

        int current = heap.size() - 1;

        // Bubble Up
        while (current > 0) {

            int parent = getParentIndex(current);

            if (heap.get(current) <= heap.get(parent))
                break;

            Collections.swap(heap, current, parent);

            current = parent;
        }
    }

    // Remove and return maximum element
    public int popMax() {

        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        int maximum = heap.get(0);

        int lastElement = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {

            heap.set(0, lastElement);

            heapifyDown(0);
        }

        return maximum;
    }

    // Restore heap property
    private void heapifyDown(int current) {

        while (true) {

            int largest = current;

            int firstChild = getFirstChildIndex(current);

            int lastChild = Math.min(firstChild + branchFactor, heap.size());

            for (int child = firstChild; child < lastChild; child++) {

                if (heap.get(child) > heap.get(largest)) {
                    largest = child;
                }
            }

            if (largest == current)
                break;

            Collections.swap(heap, current, largest);

            current = largest;
        }
    }

    // Peek maximum
    public int peekMax() {

        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }

        return heap.get(0);
    }

    // Returns heap size
    public int size() {
        return heap.size();
    }

    // Checks if heap is empty
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    // Print heap
    public void printHeap() {
        System.out.println(heap);
    }
}