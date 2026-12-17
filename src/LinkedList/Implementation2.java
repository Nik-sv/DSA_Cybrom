//package LinkedList;
//
//
////class Node {
////    int data;
////    Node prev;
////    Node next;
////
////    Node(int data) {
////        this.data = data;
////        this.prev = null;
////        this.next = null;
////    }
////}
//public class Implementation2 {
//
//
//     static Node insertAtBeginning(Node head, int val){
//
////         Write your logic
//          Node newNode = new Node(val);
//
//          if (head == null) {
//              return newNode;
//          }
//
//          newNode.next = head;
//          head.prev = newNode;
//
//          return newNode;
//
//     }
//
//
//     static Node insertAtEnd(Node head, int val){
//
////         Write your logic hear
//
//
//         Node newNode = new Node(val);
//
//         if (head == null) {
//             return newNode;
//         }
//
//         Node temp = head;
//
//         while (temp.next != null) {
//             temp = temp.next;
//         }
//
//         temp.next = newNode;
//         newNode.prev = temp;
//
//         return head;
//     }
//
//
////     Display Forward
//
//    static Node displayForwad(Node head){
//
////         Write your Logic hear
//
//        Node temp = head;
//
//        System.out.println("Forward: ");
//
//        while (temp != null) {
//            System.out.println(temp.next + "<->");
//            temp = temp.next;
//        }
//
//        System.out.println("NULL");
//
//        return temp;
//    }
//
//
//
//
////    Display Backward
//
//    static Node displayBackWard(Node head){
//
////         Write your logic hear
//
//        if (head == null) {
//            return head;
//        }
//
//        Node temp = head;
//
//        while (temp.next != null) {
//            temp = temp.next;
//        }
//
//        System.out.println("Backward");
//
//        while (temp != null) {
//            System.out.println(temp.next + "<->");
//            temp = temp.prev;
//        }
//
//
//        System.out.println("Null");
//
//        return temp;
//    }
//
//
//
//    public static void main(String[] args) {
//
//        Node head = null;
//
//        head = insertAtBeginning(head,20);
//        head = insertAtBeginning(head,10);
//
//        head = insertAtEnd(head, 30);
//        head = insertAtEnd(head,40);
//
//        displayForwad(head);
//
//        displayBackWard(head);
//
//    }
//}
