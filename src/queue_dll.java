import java.util.Scanner;

public class queue_dll {
    public static void main(String[] args) {
        Scanner masuk = new Scanner(System.in);
        QueueDLL queue = new QueueDLL();
        int choice, data;
        
        System.out.println("=== PROGRAM QUEUE DENGAN DOUBLE LINKED LIST ===");
        System.out.println("Selamat datang di program Queue!");
        System.out.println("Operasi yang tersedia:");
        System.out.println("1. Enqueue - Menambah elemen di depan");
        System.out.println("2. Dequeue - Menghapus elemen dari belakang");
        System.out.println("3. Print - Menampilkan semua elemen dalam queue");
        System.out.println("================================================");
        
        do {
            System.out.print("\nMasukkan operasi yang akan dilakukan (1:enqueue, 2:dequeue, 3:print, 0:keluar) : ");
            choice = masuk.nextInt();
            
            switch (choice) {
                case 1: {
                    System.out.print("Masukkan angka yang akan di-enqueue : ");
                    data = masuk.nextInt();
                    queue.enqueue(data);
                    System.out.println("Elemen " + data + " berhasil ditambahkan!");
                }
                    break;
                case 2: {
                    int removedData = queue.dequeue();
                    if (removedData != -1) {
                        System.out.println("Elemen " + removedData + " berhasil dihapus!");
                    }
                }
                    break;
                case 3:
                    System.out.print("Isi Queue: ");
                    queue.printAll();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan program Queue!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1, 2, 3, atau 0.");
                    break;
            }
        } while (choice != 0);
        
        masuk.close();
    }
}

class Node{
    Node next;
    Node prev;
    int data;

    public Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class QueueDLL{
    Node head;
    Node tail;
    int len;

    boolean isEmpty(){
        return head == null;
    }

    void enqueue(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            head = newNode;
            tail = newNode;
        }else{
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        len++;
    }

    int dequeue(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        } 
        if(head == tail){
            int data = head.data;
            head = tail = null;
            len--;
            return data;
        }
        else{
            int data = tail.data;
            tail = tail.prev;
            tail.next = null;
            len--;
            return data;
        }
    }

    void printAll(){
        Node current = head;
        System.out.print("(Masuk) - ");
        while(current != null){
            System.out.print(current.data + " - ");
            current = current.next;
        }
        System.out.print("(Keluar)");
        System.out.println();
    }
}
