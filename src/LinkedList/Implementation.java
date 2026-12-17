package LinkedList;


//class Node{
//
//    int val;   // khud ka value
//    Node next;  // Agle ka Address
//
//    Node(int val){
//        this.val = val;
//        this.next = null;
//    }
//}


public class Implementation {
    public static void main(String[] args) {

        // 10 -> 20 ->  30-> 40 ->  50
        Node a = new Node(10);

        Node b = new Node(20);

        Node c = new Node(30);





        // Ab ham in sab ko Connect karge

        a.next = b;
        b.next = c;


        Node temp = a;

        while(temp != null) {
        //    System.out.print(temp.val+ " ");
            temp = temp.next;
        }



    }
}