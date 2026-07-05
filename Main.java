public class Main {

    public static void main(String[] args) {

        // childrenPower = 2
        // Number of children = 2² = 4

        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(2);

        heap.insert(40);
        heap.insert(15);
        heap.insert(70);
        heap.insert(10);
        heap.insert(90);
        heap.insert(55);
        heap.insert(35);
        heap.insert(65);

        System.out.println("Heap:");

        heap.printHeap();

        System.out.println();

        System.out.println("Maximum Element: " + heap.peekMax());

        System.out.println();

        System.out.println("Removing Elements:");

        while (!heap.isEmpty()) {

            System.out.println(heap.popMax());
        }
    }
}