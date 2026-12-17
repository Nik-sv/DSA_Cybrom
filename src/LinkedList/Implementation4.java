//package LinkedList;
//
//class Node {
//    int data;
//    Node next;
//
//    Node(int data) {
//        this.data = data;
//        this.next = null;
//    }
//}
//
//class CircularLinkedList {
//
//    Node head = null;
//
//    // Insert at End
//    void insert(int data) {
////       Algorithm
//
////       1. Create a new node with given data
////       2. If head is NULL:
////            -> Make head point to the new Node.
////            -> Make newNode.next point to head.
////            -> Return
//
////        3. Create a temporary pointer and initialize it with head.
////        4. Traverse until the last node is found.
////        5. Connect the last node the newNode.
////        6. Connect the newNode to the head.
//
//
////        Pseudo Code
//
////        1. newNode = CREATE_Node(data)
////        2. IF head == NULL
////            head = newNode
////            newNode.next = head
////            Return
//
////        3. temp = head
////        4. WHILE temp.next !- head
////             temp = temp.next
////
////        5. temp.next = newNode
////        6. newNode.next = head
//
//         Node newNode = new Node(data);
//
//         if (head == null) {
//             head = newNode;
//             newNode.next = head;
//             return;
//         }
//
//         Node temp = head;
//
//         while (temp.next != head) {
//             temp = temp.next;
//        }
//
//         temp.next = newNode;
//         newNode.next = head;
//
//    }
//
//    // Display
//    void display() {
//
//    }
//
//    // Search
//    boolean search(int key) {
//
//        return false;
//    }
//
//    // Delete by Value
//    void delete(int key) {
//
//    }
//}
//
//public class Implementation4 {
//
//    public static void main(String[] args) {
//
//        CircularLinkedList list =
//                new CircularLinkedList();
//
//        list.insert(10);
//        list.insert(20);
//        list.insert(30);
//        list.insert(40);
//
//        System.out.println("Circular Linked List:");
//        list.display();
//
//        System.out.println("Search 30: "
//                + list.search(30));
//
//        list.delete(20);
//
//        System.out.println("After Deletion:");
//        list.display();
//    }
//}