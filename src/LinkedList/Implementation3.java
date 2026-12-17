
package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class CircularLinkedList {

    // CORRECTED: head variable declare kiya
    Node head = null;

    // Insert at End
    void insert(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }

        Node temp = head;

        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;
    }

    // Display
    void display() {

        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        Node temp = head;

        do {
            // CORRECTED: temp.next ki jagah temp.data print kiya
            System.out.print(temp.data + " -> ");

            temp = temp.next;

        } while (temp != head);

        System.out.println("Back to head");
    }

    // Search
    boolean search(int key) {

        if (head == null) {
            return false;
        }

        Node temp = head;

        do {
            if (temp.data == key) {
                return true;
            }

            temp = temp.next;

        } while (temp != head);

        return false;
    }

    // Delete by value
    void delete(int key) {

        if (head == null) {
            return;
        }

        // Only one Node
        if (head.data == key && head.next == head) {
            head = null;
            return;
        }

        // CORRECTED: Delete Head ka code delete()
        // method ke andar hona chahiye

        if (head.data == key) {

            Node last = head;

            while (last.next != head) {

                // CORRECTED: last.next = head ki jagah
                // last = last.next likha, taaki pointer move kare
                last = last.next;
            }

            head = head.next;
            last.next = head;

            return;
        }

        Node temp = head;

        while (temp.next != head && temp.next.data != key) {
            temp = temp.next;
        }

        if (temp.next != head) {
            temp.next = temp.next.next;
        }
    }
}

public class Implementation3 {

    public static void main(String[] args) {

        // CORRECTED: CircularLinkedList ka object banaya
        // Implementation3 ka nahi
        CircularLinkedList list = new CircularLinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        System.out.println("Circular Linked List");
        list.display();

        System.out.println("Search 30: " + list.search(30));

        list.delete(20);

        System.out.println("After Deletion");
        list.display();
    }
}
