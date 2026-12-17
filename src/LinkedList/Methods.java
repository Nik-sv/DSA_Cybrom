//package LinkedList;
//
//
//
//
////class Node {
////    int val;
////    Node next;
////
////    Node(int val) {
////        this.val = val;
////        this.next = null;
////    }
////}
//
//public class Methods {
//
//    // 1. Display Linked List
//    public static void display(Node head) {
//
//        if (head == null) {
//            System.out.println("LinkedList is Empty");
//            return;
//        }
//
//        Node temp = head;
//
//        while (temp != null) {
//           // System.out.println(temp.val + " ->");
//            temp = temp.next;
//        }
//
//        System.out.println("NULL");
//
//    }
//
//    // 2. Insert at Beginning
//    public static Node insertAtBeginning(Node head, int val) {
//
//        Node newNode = new Node(val);
//
//        newNode.next = head;
//        head = newNode;
//
//        return head;
//    }
//
//    // 3. Insert at End
//    public static Node insertAtEnd(Node head, int val) {
//
//       Node newNode = new Node(val);
//
//       if(head == null) {
//           return newNode;
//       }
//
//       Node temp = head;
//
//       while(temp.next != null) {
//           temp = temp.next;
//       }
//
//       temp.next = newNode;
//
//        return head;
//    }
//
//    // 4. Insert at Specific Position (1-based)
//    public static Node insertAtPosition(Node head, int val, int pos) {
////        Psuedo Code
//
////        1. IF pos < 1
////            RETURN head
////
////        2. IF pos == 1
////            RETURN
////        INSERT_AT_BEGINNING(head,val)
//
////        3. temp = head
////
////        4. REPEATE pos-2 TIMES
////              IF temp == NULL
////              RETURN head
////            temp = temp.next
//
////        5. IF temp ==  NULL
////             RETURN head
////
////        6. CREATE newNode
////        7. newNode.val = val
//
////        8. newNode.next = temp.next
////        9. temp.next = newNode
//
//        return head;
//    }
//
//    // 5. Delete from Beginning
//    public static Node deleteFromBeginning(Node head) {
//
//        return head;
//    }
//
//    // 6. Delete from End
//    public static Node deleteFromEnd(Node head) {
//
//        return head;
//    }
//
//    // 7. Delete by Value
//    public static Node deleteByValue(Node head, int val) {
//
//        return head;
//    }
//
//    // 8. Search Element
//    public static boolean search(Node head, int target) {
//
//        return false;
//    }
//
//    // 9. Find Length
//    public static int length(Node head) {
//
//        return 0;
//    }
//
//    // Main Method
//    public static void main(String[] args) {
//
//        Node head = null;
//
//        head = insertAtEnd(head, 10);
//        head = insertAtEnd(head, 20);
//        head = insertAtEnd(head, 30);
//        head = insertAtEnd(head, 40);
//
//        System.out.println("Original List:");
//        display(head);
//
//        head = insertAtBeginning(head, 5);
//        System.out.println("After Insert at Beginning:");
//        display(head);
//
//        head = insertAtEnd(head, 50);
//        System.out.println("After Insert at End:");
//        display(head);
//
//        head = insertAtPosition(head, 25, 4);
//        System.out.println("After Insert at Position:");
//        display(head);
//
//        head = deleteFromBeginning(head);
//        System.out.println("After Delete from Beginning:");
//        display(head);
//
//        head = deleteFromEnd(head);
//        System.out.println("After Delete from End:");
//        display(head);
//
//        head = deleteByValue(head, 25);
//        System.out.println("After Delete by Value:");
//        display(head);
//
//        System.out.println("Search 30: " + search(head, 30));
//
//        System.out.println("Length: " + length(head));
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
////
////class Node {
////    int val;
////    Node next;
////
////    Node(int val) {
////        this.val = val;
////        this.next = null;
////    }
////}
////
////public class Methods {
////
////    // 1. Display Linked List
////    public static void display(Node head) {
////
////        Node temp = head;
////
////        while (temp != null) {
////            System.out.print(temp.val + " -> ");
////            temp = temp.next;
////        }
////
////        System.out.println("NULL");
////    }
////
////    // 2. Insert at Beginning
////    public static Node insertAtBeginning(Node head, int val) {
////
////        Node newNode = new Node(val);
////
////        newNode.next = head;
////        head = newNode;
////
////        return head;
////    }
////
////    // 3. Insert at End
////    public static Node insertAtEnd(Node head, int val) {
////
////        Node newNode = new Node(val);
////
////        if (head == null) {
////            return newNode;
////        }
////
////        Node temp = head;
////
////        while (temp.next != null) {
////            temp = temp.next;
////        }
////
////        temp.next = newNode;
////
////        return head;
////    }
////
////    // 4. Insert at Specific Position (1-based)
////    public static Node insertAtPosition(
////            Node head, int val, int pos) {
////
////        if (pos < 1) {
////            return head;
////        }
////
////        Node newNode = new Node(val);
////
////        if (pos == 1) {
////            newNode.next = head;
////            return newNode;
////        }
////
////        Node temp = head;
////
////        for (int i = 1; i < pos - 1 && temp != null; i++) {
////            temp = temp.next;
////        }
////
////        if (temp == null) {
////            System.out.println("Invalid Position");
////            return head;
////        }
////
////        newNode.next = temp.next;
////        temp.next = newNode;
////
////        return head;
////    }
////
////    // 5. Delete from Beginning
////    public static Node deleteFromBeginning(Node head) {
////
////        if (head == null) {
////            return null;
////        }
////
////        return head.next;
////    }
////
////    // 6. Delete from End
////    public static Node deleteFromEnd(Node head) {
////
////        if (head == null || head.next == null) {
////            return null;
////        }
////
////        Node temp = head;
////
////        while (temp.next.next != null) {
////            temp = temp.next;
////        }
////
////        temp.next = null;
////
////        return head;
////    }
////
////    // 7. Delete by Value
////    public static Node deleteByValue(Node head, int val) {
////
////        if (head == null) {
////            return null;
////        }
////
////        if (head.val == val) {
////            return head.next;
////        }
////
////        Node temp = head;
////
////        while (temp.next != null && temp.next.val != val) {
////            temp = temp.next;
////        }
////
////        if (temp.next != null) {
////            temp.next = temp.next.next;
////        } else {
////            System.out.println("Value Not Found");
////        }
////
////        return head;
////    }
////
////    // 8. Search Element
////    public static boolean search(Node head, int target) {
////
////        Node temp = head;
////
////        while (temp != null) {
////
////            if (temp.val == target) {
////                return true;
////            }
////
////            temp = temp.next;
////        }
////
////        return false;
////    }
////
////    // 9. Find Length
////    public static int length(Node head) {
////
////        int count = 0;
////        Node temp = head;
////
////        while (temp != null) {
////            count++;
////            temp = temp.next;
////        }
////
////        return count;
////    }
////
////    // Main Method
////    public static void main(String[] args) {
////
////        Node head = null;
////
////        head = insertAtEnd(head, 10);
////        head = insertAtEnd(head, 20);
////        head = insertAtEnd(head, 30);
////        head = insertAtEnd(head, 40);
////
////        System.out.println("Original List:");
////        display(head);
////
////        head = insertAtBeginning(head, 5);
////        System.out.println("After Insert at Beginning:");
////        display(head);
////
////        head = insertAtEnd(head, 50);
////        System.out.println("After Insert at End:");
////        display(head);
////
////        head = insertAtPosition(head, 25, 4);
////        System.out.println("After Insert at Position:");
////        display(head);
////
////        head = deleteFromBeginning(head);
////        System.out.println("After Delete from Beginning:");
////        display(head);
////
////        head = deleteFromEnd(head);
////        System.out.println("After Delete from End:");
////        display(head);
////
////        head = deleteByValue(head, 25);
////        System.out.println("After Delete by Value:");
////        display(head);
////
////        System.out.println("Search 30: " + search(head, 30));
////
////        System.out.println("Length: " + length(head));
////    }
////}
