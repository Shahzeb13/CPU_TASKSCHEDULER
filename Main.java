public class Main{


    public static void main(String[] args) {
        // Deque size = 10, Initially: Front = 2, Rear = 5
        CPU_TaskScheduler scheduler = new CPU_TaskScheduler(10);
        System.out.println("Initial State:");
        scheduler.printPointers();
        System.out.println("--------------------------------");

        System.out.println("1. Insert 2 high-priority tasks:");
        scheduler.insertFront("High_1");
        scheduler.insertFront("High_2");

        System.out.println("\n2. Insert 3 low-priority tasks:");
        scheduler.insertRear("Low_1");
        scheduler.insertRear("Low_2");
        scheduler.insertRear("Low_3");

        System.out.println("\n3. Delete one task from Front:");
        scheduler.deleteFront();

        System.out.println("\n4. Delete one task from Rear:");
        scheduler.deleteRear();

        System.out.println("\n6. Final Circular Deque State:");
        scheduler.displayDeque();
    }


}