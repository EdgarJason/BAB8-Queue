import java.util.Scanner;

public class queue_index0 {
    private static final int MAX_SIZE = 100;
    Scanner masuk = new Scanner(System.in);
    int choice, i;
    char item;
    char arr_stack[] = new char[MAX_SIZE];
    int count = 0;
    int keluar = 0;
    int front, rear = 0;

    public void enqueue(char item) {
        if (rear == MAX_SIZE) {
            System.out.print("\n# Queue Penuh");
        } else {
            for (i = rear; i > 0; i--) {
                arr_stack[i] = arr_stack[i - 1];
            }
            arr_stack[0] = item;
            rear++;
            System.out.print("\n# Queue No urut/index : 0, Queue :" + item);
        }
    }

    public void dequeue() {
        if (rear == 0)
            System.out.print("\n## Queue kosong");
        else {
            char removedItem = arr_stack[rear - 1];
            System.out.print("\n##Dequeue Value :" + removedItem);
            rear--;
        }
    }

    public void printAll() {
        System.out.print("\n## Queue Size : " + rear);
        for (i = 0; i < rear; i++)
            System.out.print("\n## No Urut/index : " + i + ", Value :" + arr_stack[i]);
    }

    public void menu() {
        System.out.print("\nMasukkan operasi yang akan dilakukan (1:enqueue, 2:dequeue, 3:print) : ");
        choice = masuk.nextInt();
        masuk.nextLine(); 
        switch (choice) {
            case 1: {
                System.out.print("\nMasukkan huruf yang akan di-enqueue : ");
                item = masuk.nextLine().charAt(0);
                enqueue(item);
            }
                break;
            case 2:
                dequeue();
                break;
            case 3:
                printAll();
                break;
            default:
                System.out.print("\n1:enqueue, 2:dequeue, 3:print\n");
                keluar = 1;
                break;
        }
    }

    public static void main(String[] args) {
        queue_index0 queue = new queue_index0();
        do {
            queue.menu();
        } while (queue.keluar == 0);
    }
}
