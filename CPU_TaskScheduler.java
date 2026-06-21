public class CPU_TaskScheduler {
    private String[] deque;
    private int front;
    private int rear;
    private int capacity;
    private int size;

    // Constructor
    public CPU_TaskScheduler(int capacity) {
        this.capacity = capacity;
        this.deque = new String[capacity];
        
    
        this.front = 2;
        this.rear = 5;
        
        
        this.deque[2] = "Initial_Task_1";
        this.deque[3] = "Initial_Task_2";
        this.deque[4] = "Initial_Task_3";
        this.deque[5] = "Initial_Task_4";
        this.size = 4;
    }



    boolean isFull(){
        return this.capacity == this.size;
    }

    boolean isEmpty(){
        return this.size == 0;
    }
    // TODO: Implement logic to insert a high-priority task at the Front
    public void insertFront(String task) {
        //let say queue is not full
        if(isFull(){
            System.out.println("Queue OverFLow! Cannot Insert High Priority Task!");
            return;
        }

        if(isEmpty()){
            this.front = 0;
            this.rear = 0;
            
        }
        else{
            this.front = (front - 1 + capacity) & capacity;
        }
        
        deque[this.front] = task;
        System.out.println("High priority task scheduled");
        this.size++;
        printPointers();
    }



    
    public void insertRear(String task) {
        if(isFull()){
            System.out.println("Queue OverFLow! Cannot Insert High Priority Task!");
            return;
        }

        if(isEmpty()){
            this.front = 0;
            this.rear = 0
        }
        else{
          this.rear = (this.rear + 1) % this.capacity;
        }
        this.deque[rear] = task;
        this.size++;
        System.out.println("Low priority task scheduled.");
        
        printPointers();
    }

    // TODO: Implement logic to delete a task from the Front
    public String deleteFront() {
        if(isEmpty()){
            System.out.println("Queue is Underflowed");
            return;
        }

        if (this.front == this.rear) {
    this.front = -1;
    this.rear = -1;
} else {
    this.front = (this.front + 1) % this.capacity;
}
this.size--;
        printPointers();
        return null; 
    }

    // TODO: Implement logic to delete a task from the Rear
    public String deleteRear() {
        if(isEmpty()){
            System.out.println("Queue is Underflowed");
            return;
        }

        if (this.front == this.rear) {
    this.front = -1;
    this.rear = -1;
} else {
    this.rear = (this.rear - 1 + this.capacity) % this.capacity;
}
this.size--;
        printPointers();
        return null;
    }

    // Helper method to print Front and Rear after each operation
    public void printPointers() {
        System.out.println("Front: " + front + ", Rear: " + rear);
    }

    // TODO: Implement logic to print/draw the final state of the Deque array
    public void displayDeque() {
        
    }

}