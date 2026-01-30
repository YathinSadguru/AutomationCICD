package LinkedList;

class Node{
    int data;
    Node Next;

    Node (int data){
        this.data = data;
        this.Next = null;
    }

}

public class Create_ONE_node_and_print_its_value {
    public static void main(String args[]){
        Node node = new Node(10);
        System.out.print(node.data);
    }

}
