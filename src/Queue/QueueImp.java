
package Queue;

public class QueueImp {

    int arr[] = new int[5];
    int front;
    int rear;
    int size;


    public int size() {
        return size;
    }


    public void enqueue(int data) {
        if (rear == arr.length) {
            System.out.println("Queue is Full");
            return;
        }

        arr[rear] = data;
        rear++;
        size++;
    }

    public int dequeue() {
        if (size == 0) {
            System.out.println("Queue is Empty");
            return -1;
        }

        int data = arr[front];
        front++;
        size--;

        return data;
    }


    public void display() {
        if (size == 0) {
            System.out.println("Queue is Empty");
            return;
        }

        for (int i = front; i < rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    public static void main(String args[]) {

        QueueImp q = new QueueImp();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);


        System.out.println("Queue elements:");
        q.display();

        System.out.println("Deleted: " + q.dequeue());

        System.out.println("Updated Queue:");
        q.display();

        System.out.println("Size: " + q.size());
    }
}
