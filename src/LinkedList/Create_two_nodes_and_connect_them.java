package LinkedList;

class Problem2{
    int data;
    Problem2 next;

    Problem2(int data){
        this.data = data;
        this.next = null;
    }

}

public class Create_two_nodes_and_connect_them {
    public static void main(String args[]){
        Problem2 node = new Problem2(10);
        Problem2 nodeTwo = new Problem2(20);
        Problem2 nodeThree = new Problem2(30);

        node.next = nodeTwo;

        System.out.println(node.data +"-->"+node.next.data);
//        System.out.println(nodeTwo.data);
//        System.out.println(nodeThree.data);
    }
}
