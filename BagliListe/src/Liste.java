
public class Liste {

    class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;

        }
    }

    class List {

        Node head;
        //Başa ekleme
        
        public void BasaEkle(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
            }
        }

    }
}
